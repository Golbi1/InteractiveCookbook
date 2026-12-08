package com.example.interactivecookbook.modles;

import jakarta.persistence.*;

@Entity
@Table(name = "instructions")
public class Instruction extends Element {

    @Column(length = 2000)
    private String text;

    public Instruction() {
    }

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

    public void setText(String text) {
        this.text = text;
    }
}