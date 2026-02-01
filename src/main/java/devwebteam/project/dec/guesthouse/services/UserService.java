package devwebteam.project.dec.guesthouse.services;

import java.util.List;

import devwebteam.project.dec.guesthouse.models.User;

public interface UserService {
	public List<User> getAllUsers();
	public User addUser(User userObj);
	public void deleteUser(Long id);
	public User searchUserByEmail(String email);
	public User getUserById(Long id);

}
