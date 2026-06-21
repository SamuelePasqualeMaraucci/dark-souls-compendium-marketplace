package it.samuele.souls.controller;
import it.samuele.souls.model.Area;
import it.samuele.souls.model.Boss;
import it.samuele.souls.model.Drop;
import it.samuele.souls.model.Item;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import it.samuele.souls.service.AreaService;
import it.samuele.souls.service.BossService;
import it.samuele.souls.service.DropService;

import java.util.List;
@Controller
public class BossController {
	
	private final BossService bossService;
	private final DropService dropService;
	private final AreaService areaService;
	public BossController (BossService bossService, DropService dropService, AreaService areaService) {
		this.bossService = bossService;
		this.dropService = dropService;
		this.areaService = areaService;
	}
	

	@GetMapping ("/bosses")
	public String getBosses (@RequestParam (required = false) String name, @RequestParam (required = false) String area, Model model) {
		
		List <Boss> bosses;
		
		if (name != null && !name.isBlank()) {
			bosses = bossService.findByNameContainingIgnoreCase(name);
		} else if (area != null && !area.isBlank()) {
			bosses = bossService.findByAreaNameContainingIgnoreCase(area);
		} else {
			bosses = bossService.findAll ();
		}
		
		model.addAttribute("bosses", bosses);
		model.addAttribute("name", name);
		model.addAttribute("area", area);
		return "bosses";
	}
	

	@GetMapping("/bosses/{id}")
	public String getBossDetail (@PathVariable Long id, Model model) {
		Boss boss = bossService.findById(id);
		List <Drop> drops = dropService.findByBoss(boss);
		Area area = boss.getArea();
		model.addAttribute("boss", boss);
		model.addAttribute("drops", drops);
		model.addAttribute("area", area);
		return "boss_detail";
	}

}
