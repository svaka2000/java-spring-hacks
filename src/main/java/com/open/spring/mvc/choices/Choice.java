package com.open.spring.mvc.choices;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/** One OCS feature people can vote on. Each object is one row of the choice table and keeps its own votes. */
@Entity
public class Choice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // SQLite picks the next id
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private int up;
    private int down;

    /** JPA makes an empty object with this, then fills it from the row. */
    protected Choice() {
    }

    /** A new choice starts with no votes. */
    public Choice(String name) {
        this.name = name;
        this.up = 0;
        this.down = 0;
    }

    public void voteUp() {
        this.up++;
    }

    public void voteDown() {
        this.down++;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getUp() {
        return up;
    }

    public int getDown() {
        return down;
    }
}
