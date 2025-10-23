package com.codegnan.model;

public class AnimeTracker {

    public String AnimeName;
    public String comments;
    public int epWatched;
    public int rating;

    public AnimeTracker() {
    }

    public AnimeTracker(String AnimeName, String comments, int epWatched, int rating) {
        this.AnimeName = AnimeName;
        this.comments = comments;
        this.epWatched = epWatched;
        this.rating = rating;
    }

    public void setAnimeName(String AnimeName) {
        this.AnimeName = AnimeName;
    }

    public void setcomments(String comments) {
        this.comments = comments;
    }

    public void setepWatched(int epWatched) {
        this.epWatched = epWatched;
    }

    public void setrating(int rating) {
        this.rating = rating;
    }

    public String getAnimeName() {
        return this.AnimeName;
    }

    public String getcomments() {
        return this.comments;
    }

    public int getepWatched() {
        return this.epWatched;
    }

    public int getrating() {
        return this.rating;
    }

    @Override
    public String toString() {
        return "AnimeTracker{" +
                "AnimeName=" + AnimeName +
                ", comments='" + comments + '\'' +
                ", epWatched='" + epWatched + '\'' +
                ", rating=" + rating +
                '}';
    }

}
