package it.samuele.souls.service;

import java.util.List;
import org.springframework.stereotype.Service;
import it.samuele.souls.model.Boss;
import it.samuele.souls.model.Enemy;
import it.samuele.souls.repository.BossRepository;
import it.samuele.souls.repository.EnemyRepository;

@Service
public class EnemyService {
	
	private final EnemyRepository enemyRepository;
	public EnemyService (EnemyRepository enemyRepository) {
		this.enemyRepository = enemyRepository;
	}
	
	public List<Enemy> findAll () {
		return enemyRepository.findAll ();
	}
	
	/*public List<Enemy> findByAreaContainingIgnoreCase (String area) {
		return enemyRepository.findByAreaContainingIgnoreCase(area);
	}*/
	
	public List<Enemy> findByNameContainingIgnoreCase (String name) {
		return enemyRepository.findByNameContainingIgnoreCase(name);
	}
	
	public void save (Enemy enemy) {
		enemyRepository.save(enemy);
	}
	
	public Enemy findById (Long id) {
		return enemyRepository.findById(id).orElseThrow(()-> new RuntimeException ("Nemico non trovato con id: " + id));
	}
}
