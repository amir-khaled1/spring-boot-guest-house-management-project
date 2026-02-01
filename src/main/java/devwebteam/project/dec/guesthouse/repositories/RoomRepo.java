package devwebteam.project.dec.guesthouse.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import devwebteam.project.dec.guesthouse.models.Room;

public interface RoomRepo extends JpaRepository<Room, Long> {
	List<Room> findByHouseId(Long id);

	List<Room> findByReservationIsNull();
	

}
