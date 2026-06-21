package it.samuele.souls.model;

import java.util.ArrayList;

import java.util.List;

import jakarta.persistence.*;

@Entity
public class Boss {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	private String imageUrl;
	private int soulValue;
	private boolean isBoss;
	private boolean isUnique;	
	@Column(length = 10000)
	private String lore;
	
	@ManyToOne
	@JoinColumn(name = "area_id")
	private Area area;
	
	@Column(length = 10000)
	private String strategy;
	
	@OneToMany(mappedBy = "boss", cascade = CascadeType.ALL)
	private List<Drop> drops = new ArrayList<>();

	
	public Boss () {}
	
	public Boss (boolean isUnique, boolean isBoss, String name, Area area, String lore, String strategy, String imageUrl, int soulValue) {
		this.isUnique = isUnique;
		this.isBoss = isBoss;
		this.name = name;
		this.area = area;
		this.lore = lore;
		this.strategy = strategy;
		this.imageUrl = imageUrl;
		this.soulValue = soulValue;
	}
	

	public Long getId () {return id; }
	public String getName () {return name;}
	public Area getArea () {return area;}
	public String getLore () {return lore;}
	public String getStrategy () {return strategy;}
	public String getImageUrl () {return imageUrl;}
	public int soulValue () {return soulValue;}
	public boolean getIsUnique () {return isUnique;}
	public boolean getIsBoss () {return isBoss;}
	
	public void setName (String name) {this.name = name;}
	public void setArea (Area area) {this.area = area;}
	public void setLore (String lore) {this.lore = lore;}
	public void setStrategy (String strategy) {this.strategy = strategy;}
	public void setImageUrl (String imageUrl) {this.imageUrl = imageUrl;}
	public void setSoulValue (int soulValue) {this.soulValue = soulValue;}
	public void setIsUnique (boolean isUnique) {this.isUnique = isUnique;}
	public void setIsBoss (boolean isBoss) {this.isBoss = isBoss;}
}
