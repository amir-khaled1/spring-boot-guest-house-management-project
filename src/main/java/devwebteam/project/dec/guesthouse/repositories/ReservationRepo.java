package devwebteam.project.dec.guesthouse.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import devwebteam.project.dec.guesthouse.models.Reservation;

public interface ReservationRepo extends JpaRepository<Reservation, Long> {
	
	List<Reservation>findByUserId(Long id);

}
