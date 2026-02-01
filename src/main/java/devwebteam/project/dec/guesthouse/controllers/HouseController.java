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
import org.springframework.web.bind.annotation.RestController;

import devwebteam.project.dec.guesthouse.models.House;
import devwebteam.project.dec.guesthouse.models.User;
import devwebteam.project.dec.guesthouse.services.HouseService;
import devwebteam.project.dec.guesthouse.services.UserService;

@RequestMapping("api/houses")
@RestController
public class HouseController {
	@Autowired
	private UserService userService;
	@Autowired
	private HouseService houseService;

	@GetMapping("/{id}")
	public House getHouseById(@PathVariable Long id) {
		return houseService.getHouseById(id);
	}

	@GetMapping
	public List<House> getAllHouses() {
		return houseService.getAllHouses();
	}

	@PostMapping
	public House addHouse(@RequestBody House house) {
		User user = userService.getUserById(house.getUser().getId());
		house.setUser(user);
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
