package com.example.interactivecookbook.modles;

public class Timer implements Element {

    private int seconds;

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
}