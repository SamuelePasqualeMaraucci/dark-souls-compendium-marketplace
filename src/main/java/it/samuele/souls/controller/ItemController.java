package it.samuele.souls.controller;
import it.samuele.souls.model.Boss;
import it.samuele.souls.model.Drop;
import it.samuele.souls.model.Item;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import it.samuele.souls.service.BossService;
import it.samuele.souls.service.DropService;
import it.samuele.souls.service.ItemService;

import java.util.List;
@Controller
public class ItemController {
	
	private final ItemService itemService;
	private final DropService dropService;
	
	public ItemController (ItemService itemService, DropService dropService) {
		this.itemService = itemService;
		this.dropService = dropService;
	}
	
	/*@GetMapping ("/bosses")
	public String listBosses (Model model) {
		model.addAttribute("bosses", bossService.findAll ());
		return "bosses";
	}*/
	
	@GetMapping ("/items")
	public String getItems (@RequestParam (required = false) String name, Model model) {
		
		List <Item> items;
		
		if (name != null && !name.isBlank()) {
			items = itemService.findByNameContainingIgnoreCase(name);
		}  else {
			items = itemService.findAll ();
		}
		
		model.addAttribute("items", items);
		model.addAttribute("name", name);
		return "all_items";
	}
	
	@GetMapping ("/key_items")
	public String getKeyItems (@RequestParam (required = false) String name, Model model) {
		
		List <Item> items;
		
		if (name != null && !name.isBlank()) {
			items = itemService.findByNameContainingIgnoreCase(name);
		}  else {
			items = itemService.findAll ();
		}
		
		model.addAttribute("items", items);
		model.addAttribute("name", name);
		return "key_items";
	}
	
	@GetMapping ("/upgrade")
	public String getUpgradeItems (@RequestParam (required = false) String name, Model model) {
		
		List <Item> items;
		
		if (name != null && !name.isBlank()) {
			items = itemService.findByNameContainingIgnoreCase(name);
		}  else {
			items = itemService.findAll ();
		}
		
		model.addAttribute("items", items);
		model.addAttribute("name", name);
		return "upgrade_materials";
	}
	
	@GetMapping("/items/{id}")
	public String getItemDetail (@PathVariable Long id, Model model) {
		Item item = itemService.findById(id);
	    List<Drop> drops = dropService.findByItem(item);
		model.addAttribute("item", item);
	    model.addAttribute("drops", drops);
		return "item_detail";
	}

}
