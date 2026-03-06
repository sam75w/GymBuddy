package com.example.gymbuddy;

public class Exercise {
    private final String name;
    private final String muscle;
    private final String scheme;

    public Exercise(String name, String muscle, String scheme) {
        this.name = name;
        this.muscle = muscle;
        this.scheme = scheme;
    }

    public String getName() { return name; }
    public String getMuscle() { return muscle; }
    public String getScheme() { return scheme; }
}