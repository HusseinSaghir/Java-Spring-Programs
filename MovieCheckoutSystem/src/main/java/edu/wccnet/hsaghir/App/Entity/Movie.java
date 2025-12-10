package edu.wccnet.hsaghir.App.Entity;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "movie")
public class Movie {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    
    @Column(name = "title")
    private String title;
    
    @Column(name = "description", length = 1000)
    private String description;
    
    @Column(name = "genre")
    private String genre;
    
    @Column(name = "release_year")
    private int releaseYear;
    
    @Column(name = "total_copies")
    private int totalCopies;
    
    @Column(name = "available_copies")
    private int availableCopies;
    
    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    private List<Checkout> checkouts;
    
    public Movie() {}
    
    public Movie(String title, String description, String genre, int releaseYear, int totalCopies) {
        this.title = title;
        this.description = description;
        this.genre = genre;
        this.releaseYear = releaseYear;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }
    
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    
    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }
    
    public int getTotalCopies() { return totalCopies; }
    public void setTotalCopies(int totalCopies) { this.totalCopies = totalCopies; }
    
    public int getAvailableCopies() { return availableCopies; }
    public void setAvailableCopies(int availableCopies) { this.availableCopies = availableCopies; }
    
    public List<Checkout> getCheckouts() { return checkouts; }
    public void setCheckouts(List<Checkout> checkouts) { this.checkouts = checkouts; }
}