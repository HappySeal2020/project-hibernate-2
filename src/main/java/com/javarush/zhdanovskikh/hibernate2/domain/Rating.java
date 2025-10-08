package com.javarush.zhdanovskikh.hibernate2.domain;


import jakarta.persistence.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

//@Entity
//@Table(schema="movie", name="rating")

public enum Rating {
    G("G"),
    PG("PG"),
    PG13("PG13"),
    R("R"),
    NC17("NC17");

    private final String value;
    Rating(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
