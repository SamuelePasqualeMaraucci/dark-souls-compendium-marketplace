package it.samuele.souls.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

import it.samuele.souls.model.Area;
import it.samuele.souls.model.Boss;

public interface AreaRepository extends JpaRepository<Area, Long> {
	List <Area> findByNameContainingIgnoreCase (String name);
	Area findByName (String name);
}
