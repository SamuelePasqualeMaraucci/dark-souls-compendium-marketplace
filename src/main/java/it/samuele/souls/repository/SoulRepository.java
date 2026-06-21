package it.samuele.souls.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import it.samuele.souls.model.Soul;

public interface SoulRepository extends JpaRepository<Soul, Long> {
    List<Soul> findByNameContainingIgnoreCase(String name);
    Soul findByName (String name);
}
