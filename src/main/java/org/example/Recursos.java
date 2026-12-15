package org.example;

import javafx.scene.image.Image;

public class Recursos {

    public static Image icono() {
        return new Image(Recursos.class.getResourceAsStream("/logo.png"));
    }
}