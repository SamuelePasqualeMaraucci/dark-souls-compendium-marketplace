package it.samuele.souls.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Drop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Boss boss;

    @ManyToOne
    private Item item;
    
    @ManyToOne
    private Area area;
    
    @ManyToOne
    private Enemy enemy;
    
    int quantity;
    
    public Drop() {}

    public Drop (Boss boss, Item item, Area area, int quantity) {
        this.boss = boss;
        this.item = item;
        this.area = area;
        this.quantity = quantity;
    }
    
    public Drop (Enemy enemy, Item item, Area area, int quantity) {
    		this.enemy = enemy;
    		this.item = item;
    		this.area = area;
    		this.quantity = quantity;
    }
    
    public Drop (Boss boss, Item item, int quantity) {
    	this.boss = boss;
    	this.item = item;
    	this.quantity = quantity;
    }
    
    public Drop(Item item, Area area, int quantity) {
        this.item = item;
        this.area = area;
        this.quantity = quantity;
    }
    
    public Long getId() {return id;}
    public Boss getBoss() {return boss;}
    public Area getArea () {return area;}
    public int getQuantity () {return quantity;}
    public Enemy getEnemy () {return enemy;}
    public void setBoss(Boss boss) {this.boss = boss;}
    public Item getItem() {return item;}
    public void setItem(Item item) {this.item = item;}
    public void setArea (Area area) {this.area = area;}
    public void setQuantity (int quantity) {this.quantity = quantity;}
    public void setEnemy (Enemy enemy) {this.enemy = enemy;}
    
 }
