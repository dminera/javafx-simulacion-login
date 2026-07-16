/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.danielminera.controller;
import com.danielminera.view.LoginView;
import javafx.stage.Stage;
import com.danielminera.model.AuthSistema;
import com.danielminera.model.Usuario;
import javax.swing.JOptionPane;

public class LoginController {
    private final LoginView LOGIN_VIEW;
    private double ejeX=0;
    private double ejeY=0;
    private AuthSistema authSistema = new AuthSistema();
    
    public LoginController(LoginView loginView){
        this.LOGIN_VIEW = loginView;
        construirAcciones();
    }
    private Stage escenarioPrincipal = SceneManager.getInstanciaSceneManager().getEscenarioPrincipal();
  
    
    public void construirAcciones(){
    this.LOGIN_VIEW.getBtnCerrarVentana().setOnMouseClicked(
        (evento)->{
            System.exit(0);
        }
    );

    this.LOGIN_VIEW.setOnMouseClicked(
        (evento)->{
            ejeX = evento.getSceneX();
            ejeY = evento.getSceneY();
        }
    );

    this.LOGIN_VIEW.setOnMouseDragged(
        (evento)->{
            double ejeXDesplazamientoVentana = evento.getScreenX();
            double ejeYDesplazamientoVentana = evento.getScreenY();

            escenarioPrincipal.setX(ejeXDesplazamientoVentana - ejeX);
            escenarioPrincipal.setY(ejeYDesplazamientoVentana - ejeY);
        }
    );

    // AQUÍ VA EL LOGIN
    this.LOGIN_VIEW.getBtnIniciarSesion().setOnAction(evento -> {

        String usuario = this.LOGIN_VIEW.getTxtNombreUsuario().getText();
        String password = this.LOGIN_VIEW.getPwdClave().getText();

       if (usuario.isEmpty() || password.isEmpty()) {

    // Quitar estilos anteriores
    this.LOGIN_VIEW.getTxtNombreUsuario().setStyle("");
    this.LOGIN_VIEW.getPwdClave().setStyle("");

    // Resaltar únicamente el campo vacío
    if (usuario.isEmpty()) {
        this.LOGIN_VIEW.getTxtNombreUsuario().setStyle(
            "-fx-background-color:#FFE6E6; -fx-border-color:red; -fx-border-width:2;"
        );
    }

    if (password.isEmpty()) {
        this.LOGIN_VIEW.getPwdClave().setStyle(
            "-fx-background-color:#FFE6E6; -fx-border-color:red; -fx-border-width:2;"
        );
    }

    JOptionPane.showMessageDialog(
        null,
        "Debe completar todos los campos.",
        "Campos vacíos",
        JOptionPane.WARNING_MESSAGE
    );

    return;
}
        

        Usuario usuarioLogueado = authSistema.login(usuario, password);

if (usuarioLogueado != null) {

    this.LOGIN_VIEW.getTxtNombreUsuario().setStyle("");
    this.LOGIN_VIEW.getPwdClave().setStyle("");

    JOptionPane.showMessageDialog(
    null,
    "Bienvenido " + usuarioLogueado.getNombreCompleto()
);
    escenarioPrincipal.close();

} else {

    this.LOGIN_VIEW.getTxtNombreUsuario().setStyle(
        "-fx-border-color:red; -fx-border-width:2;"
    );

    this.LOGIN_VIEW.getPwdClave().setStyle(
        "-fx-border-color:red; -fx-border-width:2;"
    );

  JOptionPane.showMessageDialog(
    null,
    "Usuario o contraseña incorrectos.",
    "Error de inicio de sesión",
    JOptionPane.ERROR_MESSAGE
);

}

    });
    }
  }
    