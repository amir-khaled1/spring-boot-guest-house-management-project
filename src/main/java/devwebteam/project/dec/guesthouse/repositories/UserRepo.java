package devwebteam.project.dec.guesthouse.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import devwebteam.project.dec.guesthouse.models.User;

public interface UserRepo extends JpaRepository<User, Long>{
	public Optional<User> findByEmail(String email);
	public boolean existsByEmail(String email);

}
