package com.danielminera.controller;

import javafx.scene.image.Image;

public class ImageController {

    private final String RUTA_IMAGENES = "/com/danielminera/resources/";

    public Image getImageLogin(String nombreImagen) {

        return new Image(
                getClass().getResourceAsStream(
                        "/com/danielminera/resources/login-logo (1).png"
                )
        );
    }

}