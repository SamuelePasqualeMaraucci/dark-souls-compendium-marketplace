package it.samuele.souls.service;

import java.util.List;
import org.springframework.stereotype.Service;
import it.samuele.souls.model.Boss;
import it.samuele.souls.repository.BossRepository;

@Service
public class BossService {
	
	private final BossRepository bossRepository;
	public BossService (BossRepository bossRepository) {
		this.bossRepository = bossRepository;
	}
	
	public List<Boss> findAll () {
		return bossRepository.findAll ();
	}
	
	public List<Boss> findByAreaNameContainingIgnoreCase(String area) {
	    return bossRepository.findByArea_NameContainingIgnoreCase(area);
	}
	
	public List<Boss> findByNameContainingIgnoreCase (String name) {
		return bossRepository.findByNameContainingIgnoreCase(name);
	}
	
	public void save (Boss boss) {
		bossRepository.save(boss);
	}
	
	public Boss findById (Long id) {
		return bossRepository.findById(id).orElseThrow(()-> new RuntimeException ("Boss non trovato con id: " + id));
	}
}
