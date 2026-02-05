package devwebteam.project.dec.guesthouse.servicesImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import devwebteam.project.dec.guesthouse.models.User;
import devwebteam.project.dec.guesthouse.repositories.UserRepo;
import devwebteam.project.dec.guesthouse.services.UserService;

@Service
public class UserServiceImpl implements UserService {
	@Override
	public User getUserById(Long id) {
		return userRepo.findById(id).orElse(null);
	}

	@Autowired
	private UserRepo userRepo;
	@Autowired
	private PasswordEncoder pwdEncoder;
	@Override
	public List<User> getAllUsers() {
		return userRepo.findAll();
	}

	@Override
	public User addUser(User userObj) {
		if (userRepo.existsByEmail(userObj.getEmail())) {
			return null;
		}
			
		String encodedPwd = pwdEncoder.encode(userObj.getPwd());
		userObj.setPwd(encodedPwd);
		return userRepo.save(userObj);
	}

	@Override
	public void deleteUser(Long id) {
		userRepo.deleteById(id);

	}

	@Override
	public User searchUserByEmail(String email) {
		Optional<User> user = userRepo.findByEmail(email);
		return user.isPresent() ? user.get() : null;
	}

}
