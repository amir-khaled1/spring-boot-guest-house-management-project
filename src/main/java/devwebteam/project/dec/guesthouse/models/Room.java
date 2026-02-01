package devwebteam.project.dec.guesthouse.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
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
@Table(name = "rooms")
public class Room {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ROOM_ID")
	private Long id;
	private String name;
	private Integer capacity;
	private String description;
	private Double Price;
	private String stat;
	@ManyToOne
	@JoinColumn(name = "house_id")
	@JsonIgnoreProperties("rooms")
	private House house;
	@OneToOne(mappedBy = "room", cascade = CascadeType.ALL)
	
	private Reservation reservation;

	public Room() {
		super();
		// TODO Auto-generated constructor stub
	}



	public String getStat() {
		return stat;
	}



	public void setStat(String stat) {
		this.stat = stat;
	}



	public Room(String name, Integer capacity, String description, Double price, String stat, House house) {
		super();
		this.name = name;
		this.capacity = capacity;
		this.description = description;
		Price = price;
		this.stat = stat;
		this.house = house;
	}



	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getCapacity() {
		return capacity;
	}

	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Double getPrice() {
		return Price;
	}

	public void setPrice(Double price) {
		Price = price;
	}


	public House getHouse() {
		return house;
	}

	public void setHouse(House house) {
		this.house = house;
	}

	public Reservation getReservation() {
		return reservation;
	}

	public void setReservation(Reservation reservation) {
		this.reservation = reservation;
	}

	public Long getId() {
		return id;
	}

	@Override
	public String toString() {
		return "Room [id=" + id + ", name=" + name + ", capacity=" + capacity + ", description=" + description
				+ ", Price=" + Price + ", house=" + house + ", reservation=" + reservation + "]";
	}

	

}
