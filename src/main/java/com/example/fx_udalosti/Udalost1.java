package com.example.fx_udalosti;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Udalost1 extends Application {
    Button btn1, btn2;
    Label lbl1, lbl2;

    @Override
    public void start(Stage primaryStage) {
        GridPane root = new GridPane();

        btn1 = new Button("Pozdrav");
        btn2 = new Button("Pozdrav");

        lbl1 = new Label("Hihihi Fweshdžujš :3");

        btn1.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                System.out.println("Ahoj!");
            }
        });

        root.add(btn1, 0, 0);
        root.add(lbl1, 0, 1);
        root.add(btn2, 1, 1);

        Scene scene = new Scene(root, 300, 200);
        primaryStage.setScene(scene);
        primaryStage.show();


    }



    public static void main(String[] args) {
        launch(args);
    }
}