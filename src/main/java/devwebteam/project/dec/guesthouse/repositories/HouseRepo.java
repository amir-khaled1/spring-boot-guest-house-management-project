package devwebteam.project.dec.guesthouse.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import devwebteam.project.dec.guesthouse.models.House;

public interface HouseRepo extends JpaRepository<House, Long> {

	List<House> findByUserId(Long id);

	List<House> findByName(String name);

	List<House> findByAdress(String adress);

}
