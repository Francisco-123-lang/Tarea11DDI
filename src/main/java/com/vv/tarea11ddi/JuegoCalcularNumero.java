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
    private int s1;
    private int s2;
    private int totalNumero;
    private int contador;
    private final Random random = new Random();

    public Scene calcularNumero (Stage stage, Scene scene) {

        //Cajas
        VBox root = new VBox();
        HBox juegoCalcular = new HBox();
        HBox botonesFinal = new HBox();


        s1 = random.nextInt(0, 100);
        s2 = random.nextInt(0, 100);

        totalNumero = s1 + s2;

        //TITULO

        Label titulo = new Label("¡Calcula el número correcto, si fallas empiezas de nuevo!");

        //BOTONES

         //BOTONES FINAL
        Button menu = new Button("Menú");

        Button reiniciarJuego = new Button("Volver a empezar");

        botonesFinal.setSpacing(10);

        botonesFinal.setAlignment(Pos.CENTER);

        botonesFinal.getChildren().addAll(menu, reiniciarJuego);


        //BOTON ENVIAR

        Button botonEnviar = new Button("Enviar respuesta");
        botonEnviar.setAlignment(Pos.CENTER);

        //JUEGO
        Label suma1 = new Label(s1 + "   +");

        Label suma2 = new Label(Integer.toString(s2));

        TextField resultado = new TextField();

        juegoCalcular.setSpacing(10);

        juegoCalcular.setAlignment(Pos.CENTER);

        juegoCalcular.setAlignment(Pos.CENTER);

        juegoCalcular.getChildren().addAll(suma1, suma2, resultado);


        //ROOT
        root.setSpacing(10);

        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(titulo, juegoCalcular,botonEnviar, botonesFinal);

        //OnAction

        menu.setOnAction(e -> {
            contador = 0;
            stage.setScene(scene);
        });

        botonEnviar.setOnAction(e -> {

            String textoResultado;

            int resultadoFinal;

            try {
                textoResultado = resultado.getText();
                resultadoFinal = Integer.parseInt(textoResultado);

                if(resultadoFinal == totalNumero) {
                    contador++;
                    titulo.setText("¡Llevas " + contador + " aciertos!");

                    s1 = random.nextInt(0, 100);
                    s2 = random.nextInt(0, 100);

                    suma1.setText(s1 + "   +");
                    suma2.setText(Integer.toString(s2));

                    totalNumero = s1 + s2;
                } else {
                    contador = 0;
                    titulo.setText("Respuesta incorrecta, ¡llevas " + contador + " aciertos!");
                }
            } catch (Exception exception) {
                contador = 0;
                titulo.setText("Respuesta inválida, ¡llevas " + contador + " aciertos!");
            }
        });

        reiniciarJuego.setOnAction(e -> {
            titulo.setText("¡Calcula el número correcto, si fallas empiezas de nuevo!");
            contador = 0;

            s1 = random.nextInt(0, 100);
            s2 = random.nextInt(0, 100);
            suma1.setText(s1 + "   +");
            suma2.setText(Integer.toString(s2));
            totalNumero = s1 + s2;
        });

        return new Scene(root, 600, 450);
    }
}
