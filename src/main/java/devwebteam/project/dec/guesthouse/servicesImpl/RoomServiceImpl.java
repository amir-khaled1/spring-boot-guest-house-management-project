package devwebteam.project.dec.guesthouse.servicesImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import devwebteam.project.dec.guesthouse.models.Room;
import devwebteam.project.dec.guesthouse.repositories.RoomRepo;
import devwebteam.project.dec.guesthouse.services.RoomService;

@Service
public class RoomServiceImpl implements RoomService {
	@Autowired
	private RoomRepo roomRepo;

	@Override
	public Room addRoom(Room obj) {
		obj.setStat("available");
		return roomRepo.save(obj);
	}

	@Override
	public void deleteRoom(Long id) {
		roomRepo.deleteById(id);
		
	}

	@Override
	public Room editRoom(Room obj) {
		return roomRepo.save(obj);
	}

	@Override
	public List<Room> getAllRoomsForHouse(Long houseId) {
		return roomRepo.findByHouseId(houseId);
	}

	@Override
	public List<Room> getAllRooms() {
		return roomRepo.findAll();
	}

	@Override
	public Room getRoomById(Long roomId) {
		return roomRepo.findById(roomId).orElse(null);
	}



	

	

}
