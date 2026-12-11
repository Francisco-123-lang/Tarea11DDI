package com.vv.tarea11ddi;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Random;

public class JuegoCalcularNumero {
    private final Random random = new Random();
    public Scene calcularNumero (Stage stage, Scene scene) {

        //Cajas
        VBox root = new VBox();
        HBox juegoCalcular = new HBox();
        HBox botonesFinal = new HBox();


        int s1 = random.nextInt();
        int s2 = random.nextInt();

        int total = s1 + s2;

        int contador = 0;

        //TITULO

        Label titulo = new Label("¡Calcula el número correcto, si fallas empiezas de nuevo!");

        //BOTONES FINAL
        Button menu = new Button("Menú");

        Button reiniciar = new Button("Reiniciar");

        botonesFinal.setSpacing(10);

        botonesFinal.getChildren().addAll(menu, reiniciar);

        //JUEGO

        Label suma1 = new Label(Integer.toString(s1));

        Label suma2 = new Label(Integer.toString(s2));

        TextField resultado = new TextField("¡Llevas " + total + " aciertos!");

        juegoCalcular.setSpacing(10);

        juegoCalcular.setAlignment(Pos.CENTER);


        Label aciertos = new Label("¡Llevas " + contador + " aciertos!");

        juegoCalcular.setAlignment(Pos.CENTER);

        juegoCalcular.getChildren().addAll(suma1, suma2, resultado);

        //ROOT

        root.setSpacing(10);

        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(titulo, juegoCalcular, botonesFinal);

        return new Scene(root);
    }
}
