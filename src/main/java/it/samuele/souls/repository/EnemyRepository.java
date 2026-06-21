package it.samuele.souls.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

import it.samuele.souls.model.Enemy;

public interface EnemyRepository extends JpaRepository<Enemy, Long> {
	List <Enemy> findByNameContainingIgnoreCase (String name);
	Enemy findByName (String name);
}
