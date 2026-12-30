package resenja;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.Random;

public class Main02 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        // izgled
        VBox koren = new VBox(10);
        koren.setPadding(new Insets(10));
        koren.getStyleClass().add("koren");

        HBox hBox = new HBox(30);
        Label lbIspis = new Label("Ispis:");
        lbIspis.setFont(Font.font(50));
        TextArea ta = new TextArea();

        koren.getChildren().addAll(
                hBox, lbIspis, ta
        );

        // vbox levi
        VBox vBoxLevi = new VBox(10);
        Label lbIme = new Label("Unesite ime:");
        TextField tfIme = new TextField();
        Label lbGreska = new Label();
        vBoxLevi.getChildren().addAll(
                lbIme, tfIme, lbGreska
        );

        // vbox srednji
        VBox vBoxSrednji = new VBox(10);
        Label lbPol = new Label("Pol:");

        RadioButton rbZenski = new RadioButton("zenski");
        RadioButton rbMuski = new RadioButton("muski");
        ToggleGroup tg = new ToggleGroup();
        rbZenski.setToggleGroup(tg);
        rbMuski.setToggleGroup(tg);

        vBoxSrednji.getChildren().addAll(
                lbPol, rbZenski, rbMuski
        );

        // vbox desni
        VBox vBoxDesni = new VBox(10);
        Button btPotvrdi = new Button("Potvrdi");
        Button btOcisti = new Button("Ocisti");
        vBoxDesni.getChildren().addAll(
                btPotvrdi, btOcisti
        );

        // hbox
        hBox.getChildren().addAll(
                vBoxLevi, vBoxSrednji, vBoxDesni
        );

        // akcije
        btPotvrdi.setOnAction(e -> {
            String ime = tfIme.getText();
            if (ime.isEmpty()) {
                lbGreska.setText("Unesite ime!!!");
                lbGreska.setTextFill(Color.RED);
                return;
            }

            if (!rbZenski.isSelected() && !rbMuski.isSelected()) {
                lbGreska.setText("Oznacite pol!!!");
                lbGreska.setTextFill(Color.RED);
                return;
            }

            lbGreska.setText("");

            if (rbZenski.isSelected()) {
                lbIspis.setTextFill(Color.PURPLE);
            } else {
                lbIspis.setTextFill(Color.BLUE);
            }

            String anagram = anagram(ime);
            ta.appendText(anagram);
            ta.appendText("\n");
        });

        btOcisti.setOnAction(e -> {
            tfIme.clear();
            ta.clear();
            rbZenski.setSelected(false);
            rbMuski.setSelected(false);
            lbGreska.setText("");
            lbIspis.setTextFill(Color.BLACK);
        });

        // scena
        Scene scena = new Scene(koren, 400, 400);
        primaryStage.setScene(scena);
        primaryStage.setTitle("Anagrami");
        primaryStage.show();
    }

    private String anagram(String ime) {
        char[] niz = ime.toCharArray();

        Random random = new Random();
        int j;
        char pom;
        for (int i = 0; i < niz.length; i++) {
            j = random.nextInt(niz.length);
            pom = niz[i];
            niz[i] = niz[j];
            niz[j] = pom;
        }

        return String.valueOf(niz);
    }

}
