package resenja;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Main01 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        // izgled
        VBox koren = new VBox(10);
        koren.setAlignment(Pos.CENTER);

        Label lbIspis = new Label();
        Button btIspisi = new Button("Ispisi");
        Button btOcisti = new Button("Ocisti");

        koren.getChildren().addAll(
                lbIspis, btIspisi, btOcisti
        );

        // akcije
        btIspisi.setOnAction(e -> {
            lbIspis.setText("Zdravo svete! :D");
            lbIspis.setTextFill(Color.BLUE);
        });

        btOcisti.setOnAction(e -> {
            lbIspis.setText("");
        });

        // scena
        Scene scena = new Scene(koren, 400, 400);
        primaryStage.setScene(scena);
        primaryStage.setTitle("Nasa prva GUI aplikacija :)");
        primaryStage.show();
    }
}
