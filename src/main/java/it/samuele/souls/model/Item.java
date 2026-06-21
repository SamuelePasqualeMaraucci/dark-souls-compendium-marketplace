package it.samuele.souls.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
@Inheritance (strategy = InheritanceType.SINGLE_TABLE)
public class Item {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	@Lob private String description;
	private String imageUrl;
	private boolean isKey;
	protected boolean isConsumable;
	int type; //0: consumable, 1: ring, 2: upgrade material, 3: weapon, 4: spell, 5: soul
	@OneToMany(mappedBy = "item")
	private List<Drop> drops = new ArrayList<>();

	
	public Item () {}
	
	public Item (String name, String description, String imageUrl, boolean isKey, boolean isConsumable, int type) {
		this.name = name;
		this.description = description;
		this.imageUrl = imageUrl;
		this.isKey = isKey;
		this.isConsumable = isConsumable;
		this.type = type;
	}
	
	public Item (String name, String description, String imageUrl, boolean isKey, int type) {
		this.name = name;
		this.description = description;
		this.imageUrl = imageUrl;
		this.isKey = isKey;
		this.type = type;
	}
	
	public Item (String name, String description, String imageUrl, boolean isKey) {
		this.name = name;
		this.description = description;
		this.imageUrl = imageUrl;
		this.isKey = isKey;
	}
	
	 public String getUrlForType() {
	        return switch (type) {
	            case 1 -> "/rings/" + id;
	            default -> "/items/" + id;
	        };
	 }
	public Long getId () {return id;}
	public String getName () {return name;}
	//public Boss getEnemy () {return enemy;}
	public String getDescription () {return description;}
	public String getImageUrl () {return imageUrl;}
	public boolean getIsKey () {return isKey;}
	public boolean getIsConsumable () {return isConsumable;}
	public int getType () {return type;}
	public void setId (Long id) {this.id = id;}
	public void setName (String name) {this.name = name;}
	public void setIsConsumable (boolean isConsumable) {this.isConsumable = isConsumable;}
	//public void setEnemy (Boss enemy) {this.enemy = enemy;}
	public void setDescription (String description) {this.description = description;}
	public void setImageUrl (String imageUrl) {this.imageUrl = imageUrl;}
	public void setIsKey (boolean isKey) {this.isKey = isKey;}
	public void setType (int type) {this.type = type;}
	
}



