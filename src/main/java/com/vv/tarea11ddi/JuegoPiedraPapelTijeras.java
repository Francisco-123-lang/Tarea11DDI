package com.vv.tarea11ddi;

import com.sun.jdi.Value;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.awt.*;
import java.util.Random;

public class JuegoPiedraPapelTijeras {
    Random random = new Random();


    public Scene juegoPiedraPapelTijeras(Stage stage,Scene scene) {
        int i = random.nextInt(0, 3);

        //Root
        AnchorPane root = new AnchorPane();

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

        switch (i) {
            case 0 -> {
                respuesta.setText("tijera");
            }
            case 1 -> {
                respuesta.setText("papel");
            }

            case 2 -> {
                respuesta.setText("piedra");
            }
        }

        componentesBot.getChildren().addAll(textoRobot, respuesta);
        componentesBot.setSpacing(5);

        //Juntar componentes

        AnchorPane.setLeftAnchor(componentesJugador,);

        AnchorPane.setRightAnchor(componentesBot, );









        return scene;
    }
}
