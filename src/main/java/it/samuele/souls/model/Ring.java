package it.samuele.souls.model;

import jakarta.persistence.Entity;

@Entity
public class Ring extends Item {
	private String effect;
	
	public Ring () {
		super ();
	}
	
	public Ring (String name, String description, String imageUrl, boolean isKey, String effect) {
		super (name, description, imageUrl, isKey);
		this.isConsumable = false;
		this.effect = effect;
		this.type = 1;
	}
	
	public void setEffect (String effect) {
		this.effect = effect;
	}
	
	public String getEffect () {
		return effect;
	}
	
}