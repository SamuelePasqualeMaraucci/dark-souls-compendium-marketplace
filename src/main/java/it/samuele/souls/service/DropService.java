package it.samuele.souls.service;

import java.util.List;

import org.springframework.stereotype.Service;

import it.samuele.souls.model.Area;
import it.samuele.souls.model.Boss;
import it.samuele.souls.model.Drop;
import it.samuele.souls.model.Enemy;
import it.samuele.souls.model.Item;
import it.samuele.souls.model.Ring;
import it.samuele.souls.repository.DropRepository;

@Service
public class DropService {

    private final DropRepository dropRepository;

    public DropService(DropRepository dropRepository) {
        this.dropRepository = dropRepository;
    }

    public List<Drop> findByBoss(Boss boss) {
        return dropRepository.findByBoss(boss);
    }

    public List<Drop> findByItem(Item item) {
        return dropRepository.findByItem(item);
    }
    
    public List<Drop> findByArea (Area area) {
    	return dropRepository.findByArea(area);
    }
    
    public List<Drop> findByEnemy (Enemy enemy) {
    		return dropRepository.findByEnemy(enemy);
    }
    
  /*  public List<Drop> findByRing (Ring ring) {
    		return dropRepository.findByRing(ring);
    }*/
    
	public void save (Drop drop) {
		dropRepository.save(drop);
	}
	
}
