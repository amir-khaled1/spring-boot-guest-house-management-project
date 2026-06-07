package devwebteam.project.dec.guesthouse.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import devwebteam.project.dec.guesthouse.models.House;
import devwebteam.project.dec.guesthouse.models.User;
import devwebteam.project.dec.guesthouse.services.FileService;
import devwebteam.project.dec.guesthouse.services.HouseService;
import devwebteam.project.dec.guesthouse.services.UserService;

@RequestMapping("api/houses")
@RestController
public class HouseController {
	@Autowired
	private UserService userService;
	@Autowired
	private HouseService houseService;
	@Autowired
	private FileService fileService;
	@GetMapping("/{id}")
	public House getHouseById(@PathVariable Long id) {
		return houseService.getHouseById(id);
	}

	@GetMapping
	public List<House> getAllHouses() {
		return houseService.getAllHouses();
	}
// TODO change this in order to make it recieve 
//	a formData and deal with it
	// save the image
	// generate a url to the file 
	// save the house with that url
	@PostMapping
	public House addHouse(@RequestParam("name") String name,
			@RequestParam("description") String description, 
			@RequestParam("city") String city,
			@RequestParam("userId") Long userId, 
			@RequestParam("adress") String adress,
			@RequestParam("image") MultipartFile image) {
		User user = userService.getUserById(userId);
		House house = new House();
		house.setName(name);
		house.setAdress(adress);
		house.setCity(city);
		house.setDescription(description);
		house.setUser(user);
		String imgURL = fileService.createFile(image);
		
		house.setImgLink(imgURL);
		return houseService.addHouse(house);
	}

	@PutMapping
	public House editHouse(@RequestBody House house) {
		return houseService.editHouse(house);
	}

	@GetMapping("/owner/{id}")
	public List<House> getOwnerHouses(@PathVariable Long id) {
		return houseService.getAllHousesForAnOwner(id);
	}

	@DeleteMapping("/{id}")
	public void deleteHouse(@PathVariable Long id) {
		houseService.deleteHouseById(id);
	}

	@GetMapping("/name/{name}")
	public List<House> searchHousesByName(@PathVariable String name) {
		return houseService.getHousesByName(name);
	}

	@GetMapping("/adress/{adress}")
	public List<House> searchHousesByAdress(@PathVariable String adress) {
		return houseService.getHousesByAdress(adress);
	}
}
