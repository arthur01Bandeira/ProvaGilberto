package br.cesul.musicbattle.model;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.StringProperty;
import org.bson.types.ObjectId;

public class Track {
    public Track(String title, String artist, double votes) {
        this.title = title;
        this.artist = artist;
        this.votes = votes;
    }

    private ObjectId id;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public double getVotes() {
        return votes;
    }

    public void setVotes(double votes) {
        this.votes = votes;
    }

    private String title;
    private String artist;
    private double votes;

}
