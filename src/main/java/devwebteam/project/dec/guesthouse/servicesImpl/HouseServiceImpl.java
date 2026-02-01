package devwebteam.project.dec.guesthouse.servicesImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import devwebteam.project.dec.guesthouse.models.House;
import devwebteam.project.dec.guesthouse.repositories.HouseRepo;
import devwebteam.project.dec.guesthouse.services.HouseService;
@Service
public class HouseServiceImpl implements HouseService{
	@Override
	public List<House> getHousesByAdress(String adress) {
		return houseRepo.findByAdress(adress);
	}

	@Autowired
	private HouseRepo houseRepo;

	@Override
	public List<House> getAllHouses() {
		return houseRepo.findAll();
	}

	@Override
	public List<House> getAllHousesForAnOwner(Long ownerId) {
		return houseRepo.findByUserId(ownerId);
	}

	@Override
	public House getHouseById(Long id) {
		Optional<House> house = houseRepo.findById(id);
		return house.isPresent()? house.get() : null;
	}

	@Override
	public void deleteHouseById(Long id) {
		houseRepo.deleteById(id);
		
	}

	@Override
	public List<House> getHousesByName(String name) {
		return houseRepo.findByName(name);
	}

	@Override
	public House addHouse(House house) {
		return houseRepo.save(house);
	}

	@Override
	public House editHouse(House house) {
		return houseRepo.save(house);
	}
	

}
