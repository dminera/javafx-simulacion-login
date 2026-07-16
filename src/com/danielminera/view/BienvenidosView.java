/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.danielminera.view;


import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;


public class BienvenidosView extends BorderPane {
    private Label lblBienvenido;
private Label lblNombre;
private Button btnAceptar;
private VBox cajaVertical;

public BienvenidosView(){

    lblBienvenido = new Label("BIENVENIDO");

    lblNombre = new Label("Usuario");

    btnAceptar = new Button("Aceptar");

    cajaVertical = new VBox(15);

    cajaVertical.setAlignment(Pos.CENTER);

    cajaVertical.getChildren().addAll(
        lblBienvenido,
        lblNombre,
        btnAceptar
    );

    this.setCenter(cajaVertical);

}
public void setNombreUsuario(String nombre) {
    lblNombre.setText(nombre);
}
public Button getBtnAceptar() {
    return btnAceptar;
}
    
}
