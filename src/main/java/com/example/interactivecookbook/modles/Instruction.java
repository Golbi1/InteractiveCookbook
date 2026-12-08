package com.example.interactivecookbook.modles;

public class Instruction implements Element {

    private String text;

    public Instruction(String text) {
        this.text = text;
    }

    @Override
    public void print() {
        System.out.println("Instruction: " + text);
    }

    public String getText() {
        return text;
    }
}