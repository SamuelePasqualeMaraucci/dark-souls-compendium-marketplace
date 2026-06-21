package it.samuele.souls.service;

import java.util.List;
import org.springframework.stereotype.Service;
import it.samuele.souls.model.Item;
import it.samuele.souls.repository.ItemRepository;
import it.samuele.souls.repository.RingRepository;
import it.samuele.souls.model.Ring;

@Service
public class RingService {
	
	private final RingRepository ringRepository;
	public RingService (RingRepository ringRepository) {
		this.ringRepository = ringRepository;
	}
	
	public List<Ring> findAll () {
		return ringRepository.findAll ();
	}
	
	/*public List<Item> findByAreaContainingIgnoreCase (String area) {
		return ItemRepository.findByAreaContainingIgnoreCase(area);
	}*/
	
	public List<Ring> findByNameContainingIgnoreCase (String name) {
		return ringRepository.findByNameContainingIgnoreCase(name);
	}
	
	public void save (Ring ring) {
		ringRepository.save(ring);
	}
	
	public Ring findById (Long id) {
		return ringRepository.findById(id).orElseThrow(()-> new RuntimeException ("Anello non trovato con id: " + id));
	}
}
