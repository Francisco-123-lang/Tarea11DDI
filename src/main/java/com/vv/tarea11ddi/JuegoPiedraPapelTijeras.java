package com.vv.tarea11ddi;

import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.Random;

public class JuegoPiedraPapelTijeras {
    private int i;
    Random random = new Random();


    public Scene juegoPiedraPapelTijeras(Stage stage,Scene scene) {
        //Root

        AnchorPane root = new AnchorPane();


        //BotonMenu
        TilePane guardarBotonMenu = new TilePane();
        Button botonMenu = new Button("Menú");

        guardarBotonMenu.setAlignment(Pos.BOTTOM_CENTER);
        guardarBotonMenu.getChildren().add(botonMenu);
        botonMenu.setAlignment(Pos.CENTER);

        //Respuesta
        Label respuesta2 = new Label("¡Selecciona un botón para jugar contra la máquina!");

        respuesta2.setAlignment(Pos.CENTER);

        //Componentes jugador

        TilePane componentesJugador = new TilePane();

        Label textoJugador = new Label("Elige lo que vas a sacar: ");

        Button botonPiedra = new Button("Piedra");
        Button botonPapel = new Button("Papel");
        Button botonTijera = new Button("Tijera");

        componentesJugador.getChildren().addAll(textoJugador, botonPiedra, botonPapel, botonTijera);

        componentesJugador.setAlignment(Pos.CENTER);
        componentesJugador.setOrientation(Orientation.VERTICAL);

        botonPiedra.setMaxWidth(Double.MAX_VALUE);
        botonPapel.setMaxWidth(Double.MAX_VALUE);
        botonTijera.setMaxWidth(Double.MAX_VALUE);


        //Jugador Bot

        VBox componentesBot = new VBox();

        Label textoRobot = new Label("El bot ha elegido:");
        Label respuesta = new Label();

        componentesBot.getChildren().addAll(textoRobot, respuesta);
        componentesBot.setSpacing(5);

        componentesBot.setAlignment(Pos.CENTER);

        //Juntar componentes
        AnchorPane.setBottomAnchor(componentesJugador, 50.0);
        AnchorPane.setTopAnchor(componentesJugador, 50.0);
        AnchorPane.setLeftAnchor(componentesJugador, 10.0);
        AnchorPane.setRightAnchor(componentesJugador, 450.0);

        AnchorPane.setBottomAnchor(componentesBot,50.0);
        AnchorPane.setTopAnchor(componentesBot, 50.0);
        AnchorPane.setLeftAnchor(componentesBot, 480.0);
        AnchorPane.setRightAnchor(componentesBot, 10.0);

        AnchorPane.setBottomAnchor(respuesta2,350.0);
        AnchorPane.setTopAnchor(respuesta2, 50.0);
        AnchorPane.setLeftAnchor(respuesta2, 10.0);
        AnchorPane.setRightAnchor(respuesta2, 10.0);

        AnchorPane.setBottomAnchor(guardarBotonMenu,50.0);
        AnchorPane.setLeftAnchor(guardarBotonMenu, 10.0);
        AnchorPane.setRightAnchor(guardarBotonMenu, 10.0);


        root.getChildren().addAll(componentesJugador,respuesta2, componentesBot, guardarBotonMenu);


        //BotonesJuego

        botonPiedra.setOnAction(e -> {
            i = random.nextInt(0, 3);
            switch (i) {
                case 0 -> {
                    respuesta.setText("TIJERA");
                    respuesta2.setText("------GANASTE------");
                }
                case 1 -> {
                    respuesta.setText("PAPEL");
                    respuesta2.setText("------PERDISTE------");
                }
                case 2 -> {
                    respuesta.setText("PIEDRA");
                    respuesta2.setText("------EMPATE------");
                }
            }
        });

        botonPapel.setOnAction(e -> {
            i = random.nextInt(0, 3);
            switch (i) {
                case 0 -> {
                    respuesta.setText("TIJERA");
                    respuesta2.setText("------PERDISTE------");
                }
                case 1 -> {
                    respuesta.setText("PAPEL");
                    respuesta2.setText("------EMPATE------");
                }
                case 2 -> {
                    respuesta.setText("PIEDRA");
                    respuesta2.setText("------GANASTE------");
                }
            }
        });

        botonTijera.setOnAction(e -> {
            i = random.nextInt(0, 3);
            switch (i) {
                case 0 -> {
                    respuesta.setText("TIJERA");
                    respuesta2.setText("------EMPATE------");
                }
                case 1 -> {
                    respuesta.setText("PAPEL");
                    respuesta2.setText("------GANASTE------");
                }
                case 2 -> {
                    respuesta.setText("PIEDRA");
                    respuesta2.setText("------PERDISTE------");
                }
            }
        });

        //Scenes

        botonMenu.setOnAction(e -> stage.setScene(scene));

        return new Scene(root, 600, 450);
    }
}
