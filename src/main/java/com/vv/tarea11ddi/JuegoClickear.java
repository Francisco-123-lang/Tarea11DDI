package com.vv.tarea11ddi;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javax.swing.*;
import java.util.Random;

public class JuegoClickear {
    private final Random random = new Random();
    private int contador = 0;

    public Scene juegoClickear(Stage stage, Scene sceneMenu) {

        contador = 0;

        BorderPane root = new BorderPane();

        //Textos centrados

        Label contadorReal = new Label("Clickea el botón cuantas veces quieras :D");
        VBox textos = new VBox();
        textos.setAlignment(Pos.CENTER);
        textos.setSpacing(10);

        textos.getChildren().addAll(contadorReal);
        root.setTop(textos);

        //Botones finales centrados

        Button reiniciarJuego = new Button("Volver a empezar");
        Button menu = new Button("Menú");
        HBox botonesFinales = new HBox();
        botonesFinales.setAlignment(Pos.CENTER);
        botonesFinales.setSpacing(10);

        botonesFinales.getChildren().addAll(menu, reiniciarJuego);
        root.setBottom(botonesFinales);


        //Action del botón
        Button juego = new Button("¡Atrápame!");
        root.setCenter(juego);

        juego.setAlignment(Pos.CENTER);

        juego.setOnAction(e -> {
            contadorReal.setAlignment(Pos.CENTER);

            BorderPane.setMargin(juego, new Insets(random.nextInt(0, 100), random.nextInt(0, 250), random.nextInt(0, 100), random.nextInt(0, 250)));
            ++contador;

            contadorReal.setText("Ya has dado " + contador + " clicks :P");

        });

        BorderPane.setMargin(botonesFinales, new Insets(0, 0, 20, 0));

        menu.setOnAction(e -> stage.setScene(sceneMenu));
        
        reiniciarJuego.setOnAction(e -> {
            contadorReal.setText("Clickea el botón cuantas veces quieras :D");
            contador = 0;
            BorderPane.setMargin(juego, new Insets(0, 0, 0, 0));
        });

        return new Scene(root, 600, 450);
    }
}
