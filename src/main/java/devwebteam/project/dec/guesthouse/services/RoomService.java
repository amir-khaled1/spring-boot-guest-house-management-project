package devwebteam.project.dec.guesthouse.services;

import java.util.List;

import devwebteam.project.dec.guesthouse.models.Room;

public interface RoomService {
	public Room addRoom(Room obj);
	public void deleteRoom(Long id);
	public Room editRoom(Room obj);
	public List<Room> getAllRoomsForHouse(Long HouseId);
	public List<Room> getAllRooms();
	public Room getRoomById(Long roomId);
}
