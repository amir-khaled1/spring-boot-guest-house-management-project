package devwebteam.project.dec.guesthouse.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import devwebteam.project.dec.guesthouse.models.Reservation;
import devwebteam.project.dec.guesthouse.models.Room;
import devwebteam.project.dec.guesthouse.models.User;
import devwebteam.project.dec.guesthouse.services.ReservationService;
import devwebteam.project.dec.guesthouse.services.RoomService;
import devwebteam.project.dec.guesthouse.services.UserService;

@RequestMapping("api/reservations")
@RestController
public class ReservationController {
	@Autowired
	private ReservationService reservationService;
	@Autowired
	private UserService userService;
	@Autowired
	private RoomService roomService;

	@GetMapping
	public List<Reservation> getAllReservations() {
		return reservationService.getAllReservation();
	}

	@GetMapping("/{id}")
	public Reservation getReservationById(@PathVariable Long id) {
		return reservationService.findReservationById(id);
	}

	@GetMapping("/personReservations/{id}")
	public List<Reservation> getAllReservationsForPerson(@PathVariable Long id) {
		return reservationService.getAllReservationForAClient(id);
	}

	@DeleteMapping("/{id}")
	public void deleteReservation(@PathVariable Long id) {
		reservationService.deleteReservation(id);
	}

	@PostMapping
	public Reservation addReservation(@RequestBody Reservation reservation) {
		// set the user to the reservation
		User user = userService.getUserById(reservation.getUser().getId());
		reservation.setUser(user);
		// set the room to the reservation
		Room room = roomService.getRoomById(reservation.getRoom().getId());
		reservation.setRoom(room);
		return reservationService.addReservation(reservation);
	}
}