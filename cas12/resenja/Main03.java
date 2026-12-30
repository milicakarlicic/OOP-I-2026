package resenja;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main03 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        // izgled
        VBox koren = new VBox(10);
        koren.setPadding(new Insets(10));

        HBox hBox = new HBox(30);
        Button btIzracunaj = new Button("Izracunaj");
        Label lbRezultat = new Label("Rezultat:");
        TextField tfRezultat = new TextField();

        koren.getChildren().addAll(
                hBox, btIzracunaj, lbRezultat, tfRezultat
        );

        // vbox levi
        VBox vBoxLevi = new VBox(10);
        Label lbPrvi = new Label("Prvi operand: ");
        TextField tfPrvi = new TextField();
        Label lbDrugi = new Label("Drugi operand: ");
        TextField tfDrugi = new TextField();
        vBoxLevi.getChildren().addAll(
                lbPrvi, tfPrvi, lbDrugi, tfDrugi
        );

        // vbox desni
        VBox vBoxDesni = new VBox(10);
        Label lbOperacija = new Label("Operacija: ");

        ChoiceBox<Operacija> cbOperacija = new ChoiceBox<>();
        cbOperacija.getItems().addAll(
          Operacija.PLUS, Operacija.MINUS,
          Operacija.PUTA, Operacija.PODELJENO,
          Operacija.STEPEN
        );
        cbOperacija.setValue(Operacija.PLUS);

        vBoxDesni.getChildren().addAll(
                lbOperacija, cbOperacija
        );

        // hbox
        hBox.getChildren().addAll(
                vBoxLevi, vBoxDesni
        );

        // akcije
        btIzracunaj.setOnAction(e -> {
            double prvi = Double.parseDouble(tfPrvi.getText());
            double drugi = Double.parseDouble(tfDrugi.getText());

            double rezultat = izracunaj(prvi, drugi,
                    cbOperacija.getValue());
            tfRezultat.setText(rezultat + "");
        });

        // scena
        Scene scena = new Scene(koren, 350, 250);
        primaryStage.setScene(scena);
        primaryStage.setTitle("Kalkulator");
        primaryStage.show();
    }

    private double izracunaj(double prvi, double drugi, Operacija op) {
        switch (op) {
            case PLUS: return prvi + drugi;
            case MINUS: return prvi - drugi;
            case PUTA: return prvi * drugi;
            case PODELJENO: return prvi / drugi;
            case STEPEN: return Math.pow(prvi, drugi);
        }

        return 0;
    }

}
