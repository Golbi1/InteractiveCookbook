package com.example.interactivecookbook.modles;

import jakarta.persistence.*;

@Entity
@Table(name = "elements")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Element {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Element() {
    }

    public Long getId() {
        return id;
    }

    public abstract void print();

    public double getWeight() {
        return 0;
    }

    public int getTime() {
        return 0;
    }
}