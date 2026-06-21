package it.samuele.souls.service;

import java.util.List;
import org.springframework.stereotype.Service;
import it.samuele.souls.model.Item;
import it.samuele.souls.repository.ItemRepository;

@Service
public class ItemService {
	
	private final ItemRepository itemRepository;
	public ItemService (ItemRepository itemRepository) {
		this.itemRepository = itemRepository;
	}
	
	public List<Item> findAll () {
		return itemRepository.findAll ();
	}
	
	/*public List<Item> findByAreaContainingIgnoreCase (String area) {
		return ItemRepository.findByAreaContainingIgnoreCase(area);
	}*/
	
	public List<Item> findByNameContainingIgnoreCase (String name) {
		return itemRepository.findByNameContainingIgnoreCase(name);
	}
	
	public void save (Item item) {
		itemRepository.save(item);
	}
	
	public Item findById (Long id) {
		return itemRepository.findById(id).orElseThrow(()-> new RuntimeException ("Oggetto non trovato con id: " + id));
	}
}
