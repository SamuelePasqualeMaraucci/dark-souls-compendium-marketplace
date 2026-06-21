package it.samuele.souls.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import it.samuele.souls.model.Area;
import it.samuele.souls.model.Boss;
import it.samuele.souls.model.Drop;
import it.samuele.souls.model.Enemy;
import it.samuele.souls.model.Item;
import it.samuele.souls.model.Ring;

public interface DropRepository extends JpaRepository<Drop, Long> {
    List<Drop> findByBoss(Boss boss);
    List<Drop> findByItem(Item item);
    List<Drop> findByArea(Area area);
    List<Drop> findByEnemy (Enemy enemy);
  //  List <Drop> findByRing (Ring ring);
}

