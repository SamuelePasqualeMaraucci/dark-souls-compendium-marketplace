package it.samuele.souls.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

import it.samuele.souls.model.Boss;

public interface BossRepository extends JpaRepository<Boss, Long> {
	List <Boss> findByNameContainingIgnoreCase (String name);
	List<Boss> findByArea_NameContainingIgnoreCase(String area);
	Boss findByName(String name);
}
