package devwebteam.project.dec.guesthouse.DTO;

import java.util.ArrayList;
import java.util.List;

public class SignupRequest {
	private String firstName;
	private String lastName;
	private String email;
	private String pwd;
	private String telephone;
	private List<String> roles = new ArrayList<>();

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getEmail() {
		return email;
	}

	public String getPwd() {
		return pwd;
	}

	public String getTelephone() {
		return telephone;
	}

	public List<String> getRoles() {
		return roles;
	}

}
