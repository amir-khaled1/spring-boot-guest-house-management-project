package devwebteam.project.dec.guesthouse.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import devwebteam.project.dec.guesthouse.models.Role;
import devwebteam.project.dec.guesthouse.models.User;
import devwebteam.project.dec.guesthouse.repositories.RoleRepo;
import devwebteam.project.dec.guesthouse.repositories.UserRepo;

@Configuration
public class DataInitializer {
	@Bean
	CommandLineRunner initAdmin(UserRepo repo, PasswordEncoder encoder, RoleRepo roleRepo) {
		return args -> {

			if (repo.findByEmail("admin@gmail.com").isEmpty()) {

				User admin = new User();
				admin.setEmail("admin@gmail.com");
				admin.setPwd(encoder.encode("admin123"));
				admin.setFirstName("admin");
				admin.setLastName("admin");
				Role role = roleRepo.findByName("admin").orElse(null);
				List <Role> roles = new ArrayList<>();
				roles.add(role);
				admin.setRoles(roles);
				repo.save(admin);

				System.out.println("Admin created!");
			}
		};

	}
}
