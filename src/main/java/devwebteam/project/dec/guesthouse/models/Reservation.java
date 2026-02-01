package devwebteam.project.dec.guesthouse.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "reservations")
public class Reservation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "RESERVATION_ID")
	private Long id;
	private String arrivalDate;
	private String departureDate;
	private Integer reservedPlaces;
	@ManyToOne
	@JoinColumn(name = "user_id")
	@JsonIgnoreProperties("reservations")
	
	private User user;
	@OneToOne
	@JoinColumn(name = "room_id", unique = true) // unique = true to avoid many reservations to one room scenario
	@JsonIgnoreProperties("reservation")
	private Room room;

	public Reservation() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Reservation(String arrivalDate, String departureDate, Integer reservedPlaces, User user, Room room) {
		super();
		this.arrivalDate = arrivalDate;
		this.departureDate = departureDate;
		this.reservedPlaces = reservedPlaces;
		this.user = user;
		this.room = room;
	}

	public String getArrivalDate() {
		return arrivalDate;
	}

	public void setArrivalDate(String arrivalDate) {
		this.arrivalDate = arrivalDate;
	}

	public String getDepartureDate() {
		return departureDate;
	}

	public void setDepartureDate(String departureDate) {
		this.departureDate = departureDate;
	}

	public Integer getReservedPlaces() {
		return reservedPlaces;
	}

	public void setReservedPlaces(Integer reservedPlaces) {
		this.reservedPlaces = reservedPlaces;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Room getRoom() {
		return room;
	}

	public void setRoom(Room room) {
		this.room = room;
	}

	public Long getId() {
		return id;
	}

	@Override
	public String toString() {
		return "Reservation [id=" + id + ", arrivalDate=" + arrivalDate + ", departureDate=" + departureDate
				+ ", reservedPlaces=" + reservedPlaces + ", user=" + user + ", room=" + room + "]";
	}

}
