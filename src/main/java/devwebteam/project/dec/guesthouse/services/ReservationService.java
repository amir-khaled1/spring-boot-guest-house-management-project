package devwebteam.project.dec.guesthouse.services;

import java.util.List;

import devwebteam.project.dec.guesthouse.models.Reservation;

public interface ReservationService {
	public List<Reservation> getAllReservation();
	public List<Reservation> getAllReservationForAClient(Long clientId);
	public Reservation addReservation(Reservation reservation);
	public void deleteReservation(Long id);
	public Reservation findReservationById(Long id);
	public Reservation getReservationById(Long reservationId);

}
