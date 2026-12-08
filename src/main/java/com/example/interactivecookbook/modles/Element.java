package com.example.interactivecookbook.modles;

public interface Element {

    void print();

    default double getWeight() {
        return 0;
    }

    default int getTime() {
        return 0;
    }
}