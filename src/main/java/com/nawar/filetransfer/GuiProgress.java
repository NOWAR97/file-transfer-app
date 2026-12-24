package com.nawar.filetransfer;

import javafx.application.Platform;
import javafx.scene.control.Label;
import shared.ProgressListener;

public class GuiProgress implements ProgressListener {

    private Label statusLabel;

    public GuiProgress(Label statusLabel) {
        this.statusLabel = statusLabel;
    }

    @Override
    public void onProgress(long sent, long total) {
        long percent = sent * 100 / total;
        Platform.runLater(() -> statusLabel.setText("Progress: " + percent + "%"));
    }
}