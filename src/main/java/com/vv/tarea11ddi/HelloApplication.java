package com.vv.tarea11ddi;

import javafx.application.Application;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.TilePane;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    private final JuegoPiedraPapelTijeras juego3 = new JuegoPiedraPapelTijeras();
    private final JuegoCalcularNumero juego2 = new JuegoCalcularNumero();
    private final JuegoClickear juego1 = new JuegoClickear();
    private Scene sceneMenu;

    @Override
    public void start(Stage stage) {

        //MenúPrincipal
        TilePane menuPrincipal = new TilePane();

         //Materiales
        Label tituloMenu = new Label("--------- MENU ---------");
        Button botonJuegoClick = new Button("Juego Clickear");
        Button botonCalcularNumero = new Button("Juego números");
        Button botonPiedraPapelTijera = new Button("Piedra Papel Tijera");
        Button quizPreguntas = new Button("Quiz de 5 preguntas");

        botonJuegoClick.setMaxWidth(Double.MAX_VALUE);
        botonCalcularNumero.setMaxWidth(Double.MAX_VALUE);
        botonPiedraPapelTijera.setMaxWidth(Double.MAX_VALUE);
        quizPreguntas.setMaxWidth(Double.MAX_VALUE);

        menuPrincipal.getChildren().addAll(tituloMenu, botonJuegoClick, botonCalcularNumero, botonPiedraPapelTijera, quizPreguntas);
        menuPrincipal.setAlignment(Pos.CENTER);

        menuPrincipal.setVgap(5);
        menuPrincipal.setOrientation(Orientation.VERTICAL);


        //Juntar Materiales Escena Menú
        sceneMenu = new Scene(menuPrincipal, 600, 450);

        stage.setScene(sceneMenu);
        stage.show();

        botonJuegoClick.setOnAction(e -> {
            Scene sceneJuegos = juego1.juegoClickear(stage, sceneMenu);
            stage.setScene(sceneJuegos);
        });

        botonCalcularNumero.setOnAction(e -> {
            Scene sceneJuegos = juego2.calcularNumero(stage, sceneMenu);
            stage.setScene(sceneJuegos);
        });

        botonPiedraPapelTijera.setOnAction(e -> {
            Scene sceneJuego = juego3.juegoPiedraPapelTijeras(stage, sceneMenu);
            stage.setScene(sceneJuego);
        });
    }
}
