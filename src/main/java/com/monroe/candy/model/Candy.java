package com.monroe.candy.model;

import javafx.scene.paint.Color;

public class Candy {
    private int type;
    // On définit 6 couleurs pour nos bonbons
    public static final Color[] COLORS = {
            Color.RED, Color.BLUE, Color.GREEN,
            Color.YELLOW, Color.PURPLE, Color.ORANGE
    };

    public Candy(int type) {
        this.type = type;
    }

    public Color getColor() {
        return COLORS[type];
    }
}