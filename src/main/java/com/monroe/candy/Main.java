package com.monroe.candy;

import com.monroe.candy.view.Appl; // Vérifie bien que ta classe dans view s'appelle Appl
import javafx.application.Application;

public class Main {
    public static void main(String[] args) {
        // Cette ligne lance ton interface graphique
        Application.launch(Appl.class, args);
    }
}