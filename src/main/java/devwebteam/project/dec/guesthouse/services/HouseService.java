package devwebteam.project.dec.guesthouse.services;

import java.util.List;

import devwebteam.project.dec.guesthouse.models.House;

public interface HouseService {
	public List<House> getAllHouses();
	public List<House> getAllHousesForAnOwner(Long ownerId);
	public House getHouseById(Long id);
	public void deleteHouseById(Long id);
	public List<House> getHousesByName(String name);
	public List<House> getHousesByAdress(String adress);
	// public List<House> getHouseByAdress(String adress);
	public House addHouse(House house);
	public House editHouse(House house);
}
