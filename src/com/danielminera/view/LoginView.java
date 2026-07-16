
package com.danielminera.view;
import javafx.geometry.Insets;




import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.geometry.Pos;
import com.danielminera.controller.ImageController;


public class LoginView extends BorderPane {
    private static LoginView instanciaLoginView;
    private Button btnCerrarVentana;
    private Label lblTituloVentana;
    private HBox barraDeOpciones;
    private VBox cajaVertical;
    private Label lblNombreUsuario;
    private TextField txtNombreUsuario;
    private Label lblClave;
    private PasswordField pwdClave;
    private GridPane formulario;
    private ImageView imLogoLogin;
    private Button btnIniciarSesion;
    
    
    private LoginView(){
        this.setPadding(new Insets(15));
        this.setBorder(new Border(
    new BorderStroke(
        Paint.valueOf("#292C8C"),
        BorderStrokeStyle.SOLID,
        new CornerRadii(25),
        new BorderWidths(2)
    )
));        
        
        
        
        barraDeOpciones = new HBox(25);
        
        
        btnCerrarVentana = new Button("X");
        lblTituloVentana = new Label("JAVAFX - SIMULACION LOGIN");
        
        barraDeOpciones.getChildren().addAll(btnCerrarVentana,lblTituloVentana);
            
            this.setTop(barraDeOpciones);
     //Objetos del formulario
     cajaVertical = new VBox();
     cajaVertical.setSpacing(20);
     formulario = new GridPane();
     formulario.setHgap(10);
     formulario.setVgap(15);
     lblNombreUsuario = new Label("ingrese su nombre usuario");
     txtNombreUsuario = new TextField();
     lblClave = new Label("ingrese su contraseña");
     pwdClave = new PasswordField();
     
     
     txtNombreUsuario.setPromptText("Usuario");
    pwdClave.setPromptText("Contraseña");

    txtNombreUsuario.setStyle(
    "-fx-background-radius:10;" +
    "-fx-border-radius:10;"
);

    pwdClave.setStyle(
    "-fx-background-radius:10;" +
    "-fx-border-radius:10;"
);
     
     
     
     
     formulario.add(lblNombreUsuario,0,0);
     formulario.add(txtNombreUsuario,1,0);
     
     formulario.add(lblClave,0,1);
     formulario.add(pwdClave,1,1);
     
     imLogoLogin = new ImageView(new ImageController().getImageLogin("logo"));
     imLogoLogin.setFitWidth(100);
     imLogoLogin.setFitHeight(100);
     imLogoLogin.setCache(true);
     
     cajaVertical.setAlignment(Pos.CENTER);
     
     
     btnIniciarSesion = new Button("iniciar sesion");
     
     btnIniciarSesion.setStyle(
    "-fx-background-color:#292C8C;" +
    "-fx-text-fill:white;" +
    "-fx-background-radius:15;" +
    "-fx-font-size:14px;" +
    "-fx-font-weight:bold;" +
    "-fx-padding:8 25 8 25;"
);
     
     
    

    btnIniciarSesion.setOnMouseExited(e -> {
    btnIniciarSesion.setStyle(
        "-fx-background-color:#292C8C;" +
        "-fx-text-fill:white;" +
        "-fx-background-radius:15;" +
        "-fx-font-size:14px;" +
        "-fx-font-weight:bold;" +
        "-fx-cursor:hand;" +
        "-fx-padding:8 25 8 25;"
    );
});

     btnIniciarSesion.setStyle(
    "-fx-background-color:#292C8C;" +
    "-fx-text-fill:white;" +
    "-fx-background-radius:15;" +
    "-fx-font-size:14px;" +
    "-fx-font-weight:bold;" +
    "-fx-cursor:hand;"
);

    btnIniciarSesion.setOnMouseEntered(e -> {
    btnIniciarSesion.setStyle(
        "-fx-background-color:#4A4FD6;" +
        "-fx-text-fill:white;" +
        "-fx-background-radius:15;" +
        "-fx-font-size:14px;" +
        "-fx-font-weight:bold;" +
        "-fx-cursor:hand;"
    );
});

    btnIniciarSesion.setOnMouseExited(e -> {
    btnIniciarSesion.setStyle(
        "-fx-background-color:#292C8C;" +
        "-fx-text-fill:white;" +
        "-fx-background-radius:15;" +
        "-fx-font-size:14px;" +
        "-fx-font-weight:bold;" +
        "-fx-cursor:hand;"
    );
});
    btnIniciarSesion.setOnMouseEntered(e ->
    btnIniciarSesion.setStyle("-fx-background-color:#1E88E5; -fx-text-fill:white;")
);

    btnIniciarSesion.setOnMouseExited(e ->
    btnIniciarSesion.setStyle("")
);
     cajaVertical.getChildren().addAll(imLogoLogin,formulario,btnIniciarSesion);
     this.setCenter(cajaVertical);
     
     
     
    }
   

    public static LoginView getInstanciaLoginView() {
        if(instanciaLoginView == null)
            instanciaLoginView = new LoginView();
        return instanciaLoginView;
    }

    public static void setInstanciaLoginView(LoginView instanciaLoginView) {
        LoginView.instanciaLoginView = instanciaLoginView;
    }

    public Button getBtnCerrarVentana() {
        return btnCerrarVentana;
    }

    public void setBtnCerrarVentana(Button btnCerrarVentana) {
        this.btnCerrarVentana = btnCerrarVentana;
    }

    public Label getLblTituloVentana() {
        return lblTituloVentana;
    }

    public void setLblTituloVentana(Label lblTituloVentana) {
        this.lblTituloVentana = lblTituloVentana;
    }

    public HBox getBarraDeOpciones() {
        return barraDeOpciones;
    }

    public void setBarraDeOpciones(HBox barraDeOpciones) {
        this.barraDeOpciones = barraDeOpciones;
    }
    
    public TextField getTxtNombreUsuario() {
    return txtNombreUsuario;
}

public PasswordField getPwdClave() {
    return pwdClave;
}

public Button getBtnIniciarSesion() {
    return btnIniciarSesion;
}
    
    
}
