package com.nawar.filetransfer;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import client.FileClient;
import java.io.File;
public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
                FileClient client = new FileClient("localhost", 5000);
        // 1) Create the nodes
        Label titleLabel = new Label("File Transfer Client");
        Label pathLabel = new Label("File path:");
        TextField pathField = new TextField();
        Button sendButton = new Button("Send");
        Label statusLabel = new Label("Ready");

        //2) Event: what happens when the button is clicked
        sendButton.setOnAction(e -> {
          File file = new File(pathField.getText());
           statusLabel.setText("Sending...");
           Thread thread = new Thread(new SendTask(client, file, statusLabel));
            thread.start();
        });
        // 3) Put the nodes in a VBox
        VBox pane = new VBox(10);
        pane.setPadding(new Insets(15));
        pane.getChildren().addAll(titleLabel, pathLabel, pathField, sendButton, statusLabel);

        // 4) Scene and Stage
        Scene scene = new Scene(pane, 400, 220);
        primaryStage.setTitle("File Transfer");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}