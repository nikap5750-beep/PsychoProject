package com.nika.psychoproject.models;


import java.util.ArrayList;

public class Game {
    private int gameId;
    private String gameName;
    private String category;
    private int difficulty;
    private int totalPoints;
    private int numberOfQuestions;

    private ArrayList

    public Game(int gameId, String gameName, String category,
                int difficulty, int points, int numberOfQuestions) {
        this.gameId = gameId;
        this.gameName = gameName;
        this.category = category;
        this.difficulty = difficulty;
        this.points = points;
        this.numberOfQuestions = numberOfQuestions;
    }

    public int getGameId() { return gameId; }
    public String getGameName() { return gameName; }
    public String getCategory() { return category; }
    public int getDifficulty() { return difficulty; }
    public int getPoints() { return points; }
    public int getNumberOfQuestions() { return numberOfQuestions; }

    public void setPoints(int points) {
        this.points = points;
    }
}
