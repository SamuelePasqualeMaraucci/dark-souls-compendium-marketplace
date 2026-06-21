package it.samuele.souls.controller;
import it.samuele.souls.model.Boss;
import it.samuele.souls.model.Drop;
import it.samuele.souls.model.Item;
import it.samuele.souls.model.Ring;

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

import java.util.List;
@Controller
public class RingController {
	
	private final RingService ringService;
	private final DropService dropService;
	
	public RingController (RingService ringService, DropService dropService) {
		this.ringService = ringService;
		this.dropService = dropService;
	}
	
	/*@GetMapping ("/bosses")
	public String listBosses (Model model) {
		model.addAttribute("bosses", bossService.findAll ());
		return "bosses";
	}*/
	
	@GetMapping ("/rings")
	public String getRings (@RequestParam (required = false) String name, Model model) {
		
		List <Ring> rings;
		
		if (name != null && !name.isBlank()) {
			rings = ringService.findByNameContainingIgnoreCase(name);
		}  else {
			rings = ringService.findAll ();
		}
		
		model.addAttribute("rings", rings);
		model.addAttribute("name", name);
		return "rings";
	}
	
	@GetMapping("/rings/{id}")
	public String getItemDetail (@PathVariable Long id, Model model) {
		Ring ring = ringService.findById(id);
	    List<Drop> drops = dropService.findByItem(ring);
		model.addAttribute("ring", ring);
		model.addAttribute("drops", drops);
		return "rings_detail";
	}

}
