package com.example.gymbuddy;

public class Workout {

    private String title;
    private String focus;
    private int minutes;

    public Workout(String title, String focus, int minutes) {
        this.title = title;
        this.focus = focus;
        this.minutes = minutes;
    }

    public String getTitle() {
        return title;
    }

    public String getFocus() {
        return focus;
    }

    public int getMinutes() {
        return minutes;
    }
}