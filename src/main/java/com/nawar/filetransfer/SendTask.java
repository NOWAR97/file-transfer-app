package com.nawar.filetransfer;

import client.FileClient;
import java.io.File;
import java.io.IOException;
import javafx.application.Platform;
import javafx.scene.control.Label;
import shared.FileTransferException;

public class SendTask implements Runnable {

    private FileClient client;
    private File file;
    private Label statusLabel;

    public SendTask(FileClient client, File file, Label statusLabel) {
        this.client = client;
        this.file = file;
        this.statusLabel = statusLabel;
    }

    @Override
    public void run() {
        try {
            String result = client.sendFile(file, new GuiProgress(statusLabel));
            Platform.runLater(() -> statusLabel.setText("Server says: " + result));
        } catch (FileTransferException e) {
            Platform.runLater(() -> statusLabel.setText("Error: " + e.getMessage()));
        } catch (IOException e) {
            Platform.runLater(() -> statusLabel.setText("Connection error: " + e.getMessage()));
        }
    }
}