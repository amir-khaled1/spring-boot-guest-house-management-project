package devwebteam.project.dec.guesthouse.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import devwebteam.project.dec.guesthouse.models.Role;
import devwebteam.project.dec.guesthouse.models.User;
import devwebteam.project.dec.guesthouse.repositories.RoleRepo;
import devwebteam.project.dec.guesthouse.services.UserService;

@RestController
@RequestMapping("api/users")
public class UserController {
	@Autowired
	private UserService userService;
	@Autowired
	private RoleRepo roleRepo;

	@GetMapping
	public List<User> getAllUser() {
		return userService.getAllUsers();
	}

	@GetMapping("/{id}")
	public User getUserById(@PathVariable Long id) {
		return userService.getUserById(id);
	}

	@DeleteMapping("/{id}")
	public void deleteUserById(@PathVariable Long id) {
		userService.deleteUser(id);
	}

	@PostMapping
	public User addUser(@RequestBody User user) {
		List<Role> roles = new ArrayList<>();
		for (Role role: user.getRoles() ) {
			Role roleComplet = roleRepo.findByName(role.getName()).orElseThrow(()->  new RuntimeException("role not found"));
			roles.add(roleComplet);
		}
		user.setRoles(roles);
		return userService.addUser(user);
	}

}
