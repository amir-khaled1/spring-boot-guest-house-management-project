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
import devwebteam.project.dec.guesthouse.models.Room;
import devwebteam.project.dec.guesthouse.services.HouseService;
import devwebteam.project.dec.guesthouse.services.RoomService;

@RequestMapping("api/rooms")
@RestController
public class RoomController {
	@Autowired
	HouseService houseService;
	@Autowired
	private RoomService roomService;

	@GetMapping
	public List<Room> getAllRooms() {
		return roomService.getAllRooms();
	}

	@GetMapping("/{id}")
	public Room getRoomById(@PathVariable Long id) {
		return roomService.getRoomById(id);
	}

	@PostMapping
	public Room addRoom(@RequestBody Room room) {
		House house = houseService.getHouseById(room.getHouse().getId());
		room.setHouse(house);
		return roomService.addRoom(room);
	}

	@PutMapping
	public Room editRoom(@RequestBody Room room) {

		return roomService.editRoom(room);
	}

	@DeleteMapping("/{id}")
	public void deleteRoomById(@PathVariable Long id) {
		roomService.deleteRoom(id);
	}

	@GetMapping("/house/{id}")
	public List<Room> getAllRoomsForAHouse(@PathVariable Long id) {
		return roomService.getAllRoomsForHouse(id);
	}
}
