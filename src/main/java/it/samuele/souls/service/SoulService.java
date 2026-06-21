package it.samuele.souls.service;

import java.util.List;
import org.springframework.stereotype.Service;
import it.samuele.souls.model.Item;
import it.samuele.souls.model.Soul;
import it.samuele.souls.repository.ItemRepository;
import it.samuele.souls.repository.RingRepository;
import it.samuele.souls.repository.SoulRepository;

@Service
public class SoulService {
	
	private final SoulRepository soulRepository;
	public SoulService (SoulRepository soulRepository) {
		this.soulRepository = soulRepository;
	}
	
	public List<Soul> findAll () {
		return soulRepository.findAll ();
	}
		
	public List<Soul> findByNameContainingIgnoreCase (String name) {
		return soulRepository.findByNameContainingIgnoreCase(name);
	}
	
	public void save (Soul soul) {
		soulRepository.save(soul);
	}
	
	public Soul findById (Long id) {
		return soulRepository.findById(id).orElseThrow(()-> new RuntimeException ("Anima non trovato con id: " + id));
	}
}
