package it.samuele.souls.model;

import java.util.ArrayList;

import java.util.List;

import jakarta.persistence.*;

@Entity
public class Enemy {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	@Lob private String description;
	private String imageUrl;
	@OneToMany(mappedBy = "enemy")
	private List<Spawn> spawns = new ArrayList<>();
	@OneToMany(mappedBy = "enemy")
	private List<Drop> drops = new ArrayList<>();
	
	public Enemy () {}
	
	public Enemy (String name, String description, String imageUrl) {
		this.name = name;
		this.description = description;
		this.imageUrl = imageUrl;
	}
	
	 public String getUrlForType() {
	        return  "/enemies/" + id;
	        };
	
	public void setId (Long id) {this.id = id;}
	public void setName (String name) {this.name = name;}
	public void setDescription (String description) {this.description = description;}
	public void setImageUrl (String imageUrl) {this.imageUrl = imageUrl;}
	public String getName () {return name;}
	public String getDescription () {return description;}
	public String getImageUrl () {return imageUrl;}
	public Long getId () {return id;}
}
