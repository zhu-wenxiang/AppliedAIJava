package org.acme2.entity;

import jakarta.persistence.Entity;

@Entity
public class Ride {

    @jakarta.persistence.Id
    @jakarta.persistence.GeneratedValue
    private Long id;

    public String name;
    public double rating;
}
