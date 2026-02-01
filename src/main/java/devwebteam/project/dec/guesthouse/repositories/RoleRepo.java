package devwebteam.project.dec.guesthouse.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import devwebteam.project.dec.guesthouse.models.Role;

public interface RoleRepo extends JpaRepository<Role, Long> {
	Optional<Role> findByName(String name);

}
