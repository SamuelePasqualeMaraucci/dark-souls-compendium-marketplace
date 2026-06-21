package it.samuele.souls.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import it.samuele.souls.model.Area;
import it.samuele.souls.model.Enemy;
import it.samuele.souls.model.Spawn;

public interface SpawnRepository extends JpaRepository<Spawn, Long> {
    List<Spawn> findByEnemy(Enemy enemy);
    List<Spawn> findByArea(Area area);
}

