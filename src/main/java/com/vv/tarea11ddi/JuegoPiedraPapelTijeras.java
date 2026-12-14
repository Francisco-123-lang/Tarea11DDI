package com.vv.tarea11ddi;

import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.awt.*;
import java.lang.invoke.VarHandle;
import java.util.Random;

public class JuegoPiedraPapelTijeras {
    private int i;
    Random random = new Random();


    public Scene juegoPiedraPapelTijeras(Stage stage,Scene scene) {
        i = random.nextInt(0, 3);

        //Root
        AnchorPane root = new AnchorPane();

        //Respuesta
        Label respuesta2 = new Label();

        respuesta2.setAlignment(Pos.CENTER);

        HBox respuestafinal = new HBox();

        respuestafinal.getChildren().add(respuesta2);

        respuestafinal.setAlignment(Pos.CENTER);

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

        AnchorPane.setBottomAnchor(respuestafinal,350.0);
        AnchorPane.setTopAnchor(respuestafinal, 50.0);
        AnchorPane.setLeftAnchor(respuestafinal, 10.0);
        AnchorPane.setRightAnchor(respuestafinal, 10.0);

        root.getChildren().addAll(componentesJugador,respuestafinal, componentesBot);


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

        return new Scene(root, 600, 450);
    }
}
