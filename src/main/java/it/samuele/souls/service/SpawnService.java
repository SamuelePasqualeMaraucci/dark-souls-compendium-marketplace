package it.samuele.souls.service;

import java.util.List;

import org.springframework.stereotype.Service;

import it.samuele.souls.model.Area;
import it.samuele.souls.model.Boss;
import it.samuele.souls.model.Drop;
import it.samuele.souls.model.Enemy;
import it.samuele.souls.model.Item;
import it.samuele.souls.model.Ring;
import it.samuele.souls.model.Spawn;
import it.samuele.souls.repository.DropRepository;
import it.samuele.souls.repository.SpawnRepository;

@Service
public class SpawnService {

    private final SpawnRepository spawnRepository;

    public SpawnService(SpawnRepository spawnRepository) {
        this.spawnRepository = spawnRepository;
    }

    public List<Spawn> findByEnemy(Enemy enemy) {
        return spawnRepository.findByEnemy(enemy);
    }

    
    public List<Spawn> findByArea (Area area) {
    	return spawnRepository.findByArea(area);
    }
    
	public void save (Spawn spawn) {
		spawnRepository.save(spawn);
	}
	
}
