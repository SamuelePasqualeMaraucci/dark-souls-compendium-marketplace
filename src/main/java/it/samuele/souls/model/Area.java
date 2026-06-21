package it.samuele.souls.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;

@Entity
public class Area {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	@Lob private String lore;
	@OneToMany(mappedBy = "area")
	private List<Drop> drops = new ArrayList<>();
	@OneToMany(mappedBy = "area")
	private List<Spawn> spawns = new ArrayList<>();
	private String imageUrl;
	public Area () {}
	
	public Area (String name, String lore, String imageUrl) {
		this.name = name;
		this.lore = lore;
		this.imageUrl = imageUrl;
	}
	
	public Long getId () {return id;}
	public String getName () {return name;}
	public String getLore () {return lore;}
	public String getImageUrl () {return imageUrl;}
	public void setName (String name) {this.name = name;}
	public void setLore (String lore) {this.lore = lore;}
	public void setImageUrl (String imageUrl) {this.imageUrl = imageUrl;}
	
}