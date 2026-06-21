package it.samuele.souls.controller;
import it.samuele.souls.model.Boss;
import it.samuele.souls.model.Drop;
import it.samuele.souls.model.Item;
import it.samuele.souls.model.Ring;
import it.samuele.souls.model.Soul;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import it.samuele.souls.service.BossService;
import it.samuele.souls.service.DropService;
import it.samuele.souls.service.ItemService;
import it.samuele.souls.service.RingService;
import it.samuele.souls.service.SoulService;

import java.util.List;
@Controller
public class SoulController {
	
	private final SoulService soulService;
	private final DropService dropService;
	
	public SoulController (SoulService soulService, DropService dropService) {
		this.soulService = soulService;
		this.dropService = dropService;
	}
	
	@GetMapping ("/souls")
	public String getRings (@RequestParam (required = false) String name, Model model) {
		
		List <Soul> souls;
		
		if (name != null && !name.isBlank()) {
			souls = soulService.findByNameContainingIgnoreCase(name);
		}  else {
			souls = soulService.findAll ();
		}
		
		model.addAttribute("souls", souls);
		model.addAttribute("name", name);
		return "souls_page";
	}
	
	@GetMapping("/souls/{id}")
	public String getItemDetail (@PathVariable Long id, Model model) {
		Soul soul = soulService.findById(id);
	    List<Drop> drops = dropService.findByItem(soul);
		model.addAttribute("soul", soul);
		model.addAttribute("drops", drops);
		return "souls_detail";
	}

}
