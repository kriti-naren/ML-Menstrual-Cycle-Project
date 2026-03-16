package com.example.finalproject;

public class Model {
    String question, answer;
    boolean isVisible=false;

    public Model(String question, String answer, boolean isVisible) {
        this.question = question;
        this.answer = answer;
        this.isVisible = isVisible;
    }
}
