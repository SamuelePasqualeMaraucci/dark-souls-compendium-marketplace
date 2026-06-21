package it.samuele.souls.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import it.samuele.souls.model.Ring;

public interface RingRepository extends JpaRepository<Ring, Long> {
    List<Ring> findByNameContainingIgnoreCase(String name);
    Ring findByName(String name);
}
