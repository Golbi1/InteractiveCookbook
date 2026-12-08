package com.example.interactivecookbook.modles;

import jakarta.persistence.*;

@Entity
@Table(name = "timers")
public class Timer extends Element {

    private int seconds;

    public Timer() {
    }

    public Timer(int seconds) {
        this.seconds = seconds;
    }

    @Override
    public void print() {
        System.out.println("Timer: " + seconds + " seconds");
    }

    @Override
    public int getTime() {
        return seconds;
    }

    public int getSeconds() {
        return seconds;
    }

    public void setSeconds(int seconds) {
        this.seconds = seconds;
    }
}