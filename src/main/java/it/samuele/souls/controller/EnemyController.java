package it.samuele.souls.controller;
import it.samuele.souls.model.Area;

import it.samuele.souls.model.Boss;
import it.samuele.souls.model.Drop;
import it.samuele.souls.model.Enemy;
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
public class EnemyController {
	
	private final EnemyService enemyService;
	private final AreaService areaService;
	private final SpawnService spawnService;
	private final DropService dropService;
	
	public EnemyController (EnemyService enemyService, AreaService areaService, SpawnService spawnService, DropService dropService) {
		this.enemyService = enemyService;
		this.areaService = areaService;
		this.spawnService = spawnService;
		this.dropService = dropService;
	}
	

	@GetMapping ("/enemies")
	public String getEnemies (@RequestParam (required = false) String name, Model model) {
		
		List <Enemy> enemies;
		
		if (name != null && !name.isBlank()) {
			enemies = enemyService.findByNameContainingIgnoreCase(name);
		} else {
			enemies = enemyService.findAll ();
		}
		
		model.addAttribute("enemies", enemies);
		model.addAttribute("name", name);
	//	model.addAttribute("area", area);
		return "enemies";
	}
	

	@GetMapping("/enemies/{id}")
	public String getEnemyDetail (@PathVariable Long id, Model model) {
		Enemy enemy = enemyService.findById(id);
		List <Spawn> spawns = spawnService.findByEnemy(enemy);
		List <Drop> drops = dropService.findByEnemy(enemy);
		//List <Drop> drops = dropService.findByEnemy(boss);
		//Area area = areaService.findByName(nomeArea);
	//	List<Item> drops = dropItemService.findByEnemy(boss);
		model.addAttribute("enemy", enemy);
		model.addAttribute ("spawns", spawns);
		model.addAttribute ("drops", drops);
	//  model.addAttribute("drops", drops);
	//	model.addAttribute("area", area);
		return "enemy_detail";
	}

}
