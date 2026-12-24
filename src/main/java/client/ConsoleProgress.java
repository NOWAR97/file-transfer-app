package client;

import shared.ProgressListener;

public class ConsoleProgress implements ProgressListener {

    @Override
    public void onProgress(long sent, long total) {
        System.out.println("Progress: " + (sent * 100 / total) + "%");
    }
}