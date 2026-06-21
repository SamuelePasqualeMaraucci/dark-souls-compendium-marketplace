package it.samuele.souls.service;

import java.util.List;
import org.springframework.stereotype.Service;

import it.samuele.souls.model.Area;
import it.samuele.souls.repository.AreaRepository;

@Service
public class AreaService {
	
	private final AreaRepository areaRepository;
	
	public AreaService (AreaRepository areaRepository) {
		this.areaRepository = areaRepository;
	}
	
	public List<Area> findAll () {
		return areaRepository.findAll ();
	}
	
	public List<Area> findByNameContainingIgnoreCase (String name) {
		return areaRepository.findByNameContainingIgnoreCase(name);
	}
	
	public Area findByName (String name) {
		return areaRepository.findByName(name);
	}
	
	public void save (Area area) {
		areaRepository.save(area);
	}
	
	public Area findById (Long id) {
		return areaRepository.findById(id).orElseThrow(()-> new RuntimeException ("Area non trovata con id: " + id));
	}
}
