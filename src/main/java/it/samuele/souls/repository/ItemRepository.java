package it.samuele.souls.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import it.samuele.souls.model.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {
    List<Item> findByNameContainingIgnoreCase(String name);
    Item findByName (String name);
}
