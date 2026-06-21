package it.samuele.souls.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Spawn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Enemy enemy;
    
    @ManyToOne
    private Area area;
    
    int soulValue; 
    String note;
    boolean respawn;
    
    public Spawn () {}

    public Spawn (Enemy enemy, Area area, int soulValue, String note, boolean respawn) {
        this.enemy = enemy;
        this.area = area;
        this.soulValue = soulValue;
        this.note = note;
        this.respawn = respawn;
    }
    
    public Long getId() {return id;}
    public Enemy getEnemy() {return enemy;}
    public Area getArea () {return area;}
    public int getSoulValue () {return soulValue;}
    public String getNote () {return note;}
    public boolean getRespawn () {return respawn;}
    public void setEnemy(Enemy enemy) {this.enemy = enemy;}
    public void setArea (Area area) {this.area = area;}
    public void setSoulValue (int soulValue) {this.soulValue = soulValue;}
    public void setId (Long id) {this.id = id;}
    public void setNote (String note) {this.note = note;}
    public void setRespawn (boolean respawn) {this.respawn = respawn;}
}
    