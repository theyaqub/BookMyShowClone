
package com.alpha.theaterService.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String title;
    private String description;
    @Column(name = "movie_cast")
    private String cast;
    private String language;
    @Column(nullable = false)
    private int duration;
    
    // Parameterized Constructor
    public Movie( String title, String description, String cast, String language, int duration) {
		super();
		this.title = title;
		this.description = description;
		this.cast = cast;
		this.language = language;
		this.duration = duration;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	// Default Constructor
    public Movie() {
    }

   

    // Getters and Setters

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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

    public String getCast() {
        return cast;
    }

    public void setCast(String cast) {
        this.cast = cast;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    @Override
	public String toString() {
		return "Movie [id=" + id + ", title=" + title + ", description=" + description + ", cast=" + cast
				+ ", language=" + language + ", duration=" + duration + "]";
	}
}
