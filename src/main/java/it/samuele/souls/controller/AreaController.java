package it.samuele.souls.controller;
import it.samuele.souls.model.Area;
import it.samuele.souls.model.Boss;
import it.samuele.souls.model.Drop;
import it.samuele.souls.model.Item;
import it.samuele.souls.model.Spawn;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import it.samuele.souls.service.AreaService;
import it.samuele.souls.service.BossService;
import it.samuele.souls.service.DropService;
import it.samuele.souls.service.EnemyService;
import it.samuele.souls.service.SpawnService;

import java.util.List;
@Controller
public class AreaController {
	
	private final AreaService areaService;
	private final DropService dropService;
	private final SpawnService spawnService;
	
	public AreaController (AreaService areaService, DropService dropService, SpawnService spawnService) {
		this.areaService = areaService;
		this.dropService = dropService;
		this.spawnService = spawnService;
	}
	

	@GetMapping ("/areas")
	public String getAreas (@RequestParam (required = false) String name, Model model) {
		
		List <Area> areas;
		
		if (name != null && !name.isBlank()) {
			areas = areaService.findByNameContainingIgnoreCase(name);
		} else {
			areas = areaService.findAll ();
		}
		
		model.addAttribute("areas", areas);
		model.addAttribute("name", name);

		return "areas";
	}
	

	@GetMapping("/areas/{id}")
	public String getAreaDetail (@PathVariable Long id, Model model) {
		Area area = areaService.findById(id);
		List <Drop> drops = dropService.findByArea(area);
		List <Spawn> spawns = spawnService.findByArea(area);
	//	List<Item> drops = dropItemService.findByEnemy(boss);
		model.addAttribute("area", area);
		model.addAttribute("drops", drops);
		model.addAttribute("spawns", spawns);
	//	model.addAttribute("drops", drops);
		return "area_detail";
	}

}
