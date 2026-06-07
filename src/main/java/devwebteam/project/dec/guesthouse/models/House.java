package devwebteam.project.dec.guesthouse.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "houses")
public class House {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "HOUSE_ID")
	private Long id;
	private String name;
	private String adress;
	private String description;
	private String city;
	private String imgLink;
	@OneToMany(mappedBy = "house", cascade = CascadeType.ALL)
	private List<Room> rooms;
	@ManyToOne
	@JoinColumn(name = "user_id")
	@JsonIgnoreProperties("houses")
	private User user;

	public House() {
		super();
		// TODO Auto-generated constructor stub
	}



	public String getImgLink() {
		return imgLink;
	}



	public void setImgLink(String imgLink) {
		this.imgLink = imgLink;
	}



	public House(String name, String adress, String description, String city, String imgLink, List<Room> rooms,
			User user) {
		super();
		this.name = name;
		this.adress = adress;
		this.description = description;
		this.city = city;
		this.imgLink = imgLink;
		this.rooms = rooms;
		this.user = user;
	}



	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAdress() {
		return adress;
	}

	public void setAdress(String adress) {
		this.adress = adress;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public List<Room> getRooms() {
		return rooms;
	}

	public void setRooms(List<Room> room) {
		this.rooms = room;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Long getId() {
		return id;
	}



	@Override
	public String toString() {
		return "House [id=" + id + ", name=" + name + ", adress=" + adress + ", description=" + description + ", city="
				+ city + ", imgLink=" + imgLink + ", rooms=" + rooms + ", user=" + user + "]";
	}

	

}
