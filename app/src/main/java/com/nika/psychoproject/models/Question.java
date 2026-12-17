package com.nika.psychoproject.models;


import java.util.Arrays;

public class Question {
    private int questionId;
    private String questionText;
    private String category;
    private String[] answers;
    private int correctAnswer;
    private String explanation;
    private int difficulty;

    public Question(int questionId, String questionText,
                    String category, String[] answers,
                    int correctAnswer, String explanation,
                    int difficulty) {
        this.questionId = questionId;
        this.questionText = questionText;
        this.category = category;
        this.answers = answers;
        this.correctAnswer = correctAnswer;
        this.explanation = explanation;
        this.difficulty = difficulty;
    }

    public Question() {
    }

    public int getQuestionId() { return questionId; }
    public String getQuestionText() { return questionText; }
    public String getCategory() { return category; }
    public String[] getAnswers() { return answers; }
    public int getCorrectAnswer() { return correctAnswer; }
    public String getExplanation() { return explanation; }
    public int getDifficulty() { return difficulty; }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setAnswers(String[] answers) {
        this.answers = answers;
    }

    public void setCorrectAnswer(int correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    @Override
    public String toString() {
        return "Question{" +
                "questionId=" + questionId +
                ", questionText='" + questionText + '\'' +
                ", category='" + category + '\'' +
                ", answers=" + Arrays.toString(answers) +
                ", correctAnswer=" + correctAnswer +
                ", explanation='" + explanation + '\'' +
                ", difficulty=" + difficulty +
                '}';
    }
}
