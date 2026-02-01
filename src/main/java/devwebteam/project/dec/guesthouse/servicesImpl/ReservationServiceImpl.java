package devwebteam.project.dec.guesthouse.servicesImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import devwebteam.project.dec.guesthouse.models.Reservation;
import devwebteam.project.dec.guesthouse.models.Room;
import devwebteam.project.dec.guesthouse.repositories.ReservationRepo;
import devwebteam.project.dec.guesthouse.services.ReservationService;

@Service
public class ReservationServiceImpl implements ReservationService {
	@Autowired
	private ReservationRepo reservationRepo;
	
	@Override
	public List<Reservation> getAllReservation() {
		return reservationRepo.findAll();
	}

	@Override
	public Reservation findReservationById(Long id) {
		Optional<Reservation> reservation = reservationRepo.findById(id);
		return reservation.isPresent() ? reservation.get() : null;
	}

	@Override
	public List<Reservation> getAllReservationForAClient(Long clientId) {
		return reservationRepo.findByUserId(clientId);
	}

	@Override
	public Reservation addReservation(Reservation reservation) {
		Room reservationRoom = reservation.getRoom();
		reservationRoom.setStat("occupied");
		return reservationRepo.save(reservation);
	}

	@Override
	public void deleteReservation(Long id) {
		Reservation reservation = reservationRepo.findById(id).orElse(null);
		Room room = reservation.getRoom();
		room.setReservation(null);
		reservation.setRoom(null);
		room.setStat("available");
		reservationRepo.deleteById(id);

	}

	@Override
	public Reservation getReservationById(Long reservationId) {

		return reservationRepo.findById(reservationId).orElse(null);
	}

}
