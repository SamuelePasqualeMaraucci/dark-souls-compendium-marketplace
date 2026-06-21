package it.samuele.souls.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
@Entity
public class TradePost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    @ManyToOne
    private User author;

    @ManyToOne
    private Area meetingArea;
    
    private String requestedItem;

    private String offeredItem;
    
    public TradePost() {}
    
    public String getRequestedItem() {
        return requestedItem;
    }

    public void setRequestedItem(String requestedItem) {
        this.requestedItem = requestedItem;
    }

    public String getOfferedItem() {
        return offeredItem;
    }

    public void setOfferedItem(String offeredItem) {
        this.offeredItem = offeredItem;
    }
    
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }

    public Area getMeetingArea() {
        return meetingArea;
    }

    public void setMeetingArea(Area meetingArea) {
        this.meetingArea = meetingArea;
    }
    
    public TradePost(
            String title,
            String description,
            String requestedItem,
            String offeredItem,
            User author,
            Area meetingArea) {

        this.title = title;
        this.description = description;
        this.requestedItem = requestedItem;
        this.offeredItem = offeredItem;
        this.author = author;
        this.meetingArea = meetingArea;
    }
    
}