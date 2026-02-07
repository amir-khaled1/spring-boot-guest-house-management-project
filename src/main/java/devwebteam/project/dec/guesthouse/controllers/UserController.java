package devwebteam.project.dec.guesthouse.controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import devwebteam.project.dec.guesthouse.DTO.LoginRequest;
import devwebteam.project.dec.guesthouse.DTO.SignupRequest;
import devwebteam.project.dec.guesthouse.auth.JwtUtil;
import devwebteam.project.dec.guesthouse.models.Role;
import devwebteam.project.dec.guesthouse.models.User;
import devwebteam.project.dec.guesthouse.repositories.RoleRepo;
import devwebteam.project.dec.guesthouse.services.UserService;
import devwebteam.project.dec.guesthouse.servicesImpl.UserServiceImpl;

@RequestMapping("api/users")
@RestController
public class UserController {

	@Autowired
	private UserService userService;
	@Autowired
	private UserServiceImpl userServiceImpl;
	@Autowired
	private RoleRepo roleRepository;
	@Autowired
	UserDetailsService userDetailsService;
	@Autowired
	AuthenticationManager authenticationManager;
	private final JwtUtil jwtUtil = new JwtUtil();

	@PostMapping("/signup")
	public ResponseEntity<?> addUser(@RequestBody SignupRequest signUpRequest) {
		User user = new User();
		user.setFirstName(signUpRequest.getFirstName());
		user.setLastName(signUpRequest.getLastName());
		user.setEmail(signUpRequest.getEmail());
		user.setPwd(signUpRequest.getPwd());
		user.setTelephone(signUpRequest.getTelephone());
		List<Role> roles = new ArrayList<>();
		for (String roleName : signUpRequest.getRoles()) {
			Role role = roleRepository.findByName(roleName)
					.orElseThrow(() -> new RuntimeException("Role not found: " + roleName));
			roles.add(role);
		}
		user.setRoles(roles);
		User createdUser = userService.addUser(user);
		if (createdUser == null) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", "Email is used"));
		}
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(Map.of("message", "User created with success", "user", createdUser));
	}

	@PostMapping("/login")
	public ResponseEntity<?> signin(@RequestBody LoginRequest loginRequest) {
		Map<String, Object> map = new HashMap<>();
		try {
			Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPwd()));
			if (authentication.isAuthenticated()) {
				UserDetails userDetails = userDetailsService.loadUserByUsername(loginRequest.getEmail());
				User user = userServiceImpl.searchUserByEmail(loginRequest.getEmail());
				String token = jwtUtil.createToken(userDetails, user);
				map.put("status", HttpStatus.OK.value());
				map.put("message", "Authentication successful");
				map.put("token", token);
				return ResponseEntity.ok(map);
			} else {
				map.put("status", HttpStatus.UNAUTHORIZED.value());
				map.put("message", "Authentication failed");
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(map);
			}
		} catch (BadCredentialsException ex) {
			map.put("status", HttpStatus.UNAUTHORIZED.value());
			map.put("message", "Bad credentials");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(map);
		} catch (LockedException ex) {
			map.put("status", HttpStatus.UNAUTHORIZED.value());
			map.put("message", "Your account is locked");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(map);
		} catch (DisabledException ex) {
			map.put("status", HttpStatus.UNAUTHORIZED.value());
			map.put("message", "Your account is disabled");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(map);
		} catch (AuthenticationException ex) {
			map.put("status", HttpStatus.UNAUTHORIZED.value());
			map.put("message", "Authentication failed");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(map);
		}
	}
	// add preAuthorize admin
	@DeleteMapping("/{id}")
	public void deleteUser(@PathVariable Long id) {
		userService.deleteUser(id);
		
	}
	@GetMapping
	public List<User> getAllUsers() {
		return userService.getAllUsers();
	}

}