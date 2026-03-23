package com.example.moviedatabasesystem.model;

public class Movie {
    private String title;
    private Integer year;
    private String genre;
    private String posterResource;


    public Movie(String title, Integer year, String genre, String posterResource) {
        this.genre = genre;
        this.year = year;
        this.genre = genre;
        this.posterResource = posterResource;
    }

    public Movie(){}

    public String getTitle(){
        return this.title;
    }
    public void setTitle(String title){
        this.title = title;
    }

    public Integer getYear(){
        return this.year;
    }
    public void setYear(Integer year){
        this.year = year;
    }

    public String getGenre(){
        return this.genre;
    }
    public void setGenre(String genre){
        this.genre = genre;
    }

    public String getPosterResource(){
        return this.posterResource;
    }
    public void setPosterResource(String posterResource){
        this.posterResource = posterResource;
    }
}
