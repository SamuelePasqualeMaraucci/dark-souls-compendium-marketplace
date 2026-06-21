package it.samuele.souls.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Soul extends Item{
    @OneToOne
    Boss enemy;
    int soulValue;
    
    public Soul () {
    	super ();
    }
    
	public Soul (String name, String description, String imageUrl, boolean isKey, int soulValue) {
		super (name, description, imageUrl, isKey);
		this.soulValue = soulValue;
		this.isConsumable = false;
		this.type = 5;
	}

	public int getsoulValue () {
		return soulValue;
	}
	
	public void setsoulValue (int soulValue) {
		this.soulValue = soulValue;
	}
}