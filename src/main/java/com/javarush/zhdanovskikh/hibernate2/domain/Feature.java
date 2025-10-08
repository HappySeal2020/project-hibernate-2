package com.javarush.zhdanovskikh.hibernate2.domain;

import static java.util.Objects.isNull;

public enum Feature {
    DELETED_SCENES("Deleted scenes"),
    BEHIND_THE_SCENES("Behind the Scenes"),
    TRAILERS("Trailers"),
    COMMENTARIES("Commentaries");

    private final String value;

    Feature(String value) {
        this.value = value;
    }

    public static Feature getFeatureByValue(String value) {
        if (isNull (value) || value.isEmpty()) {
            return null;
        }
        Feature[] features = Feature.values();
        for (Feature feature : features) {
            if (feature.value.equals (value)) {
                return feature;
            }
        }
        return null;
    }

    public String getValue() {
        return value;
    }
}
