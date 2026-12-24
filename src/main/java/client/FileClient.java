package client;

import java.io.*;
import java.net.*;
import shared.*;

public class FileClient {

    private String host;
    private int port;

    public FileClient(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public String sendFile(File file, ProgressListener listener) throws IOException, FileTransferException {
        if (!file.exists()) {
            throw new FileTransferException("File not found: " + file.getName());
        }

        try (Socket socket = new Socket(host, port)) {
            DataInputStream in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            // 1) Send the header
            out.writeUTF("SEND|" + file.getName() + "|" + file.length());

            // 2) Wait for OK
            String reply = in.readUTF();
            if (!reply.equals("OK")) {
                throw new FileTransferException("Server refused: " + reply);
            }

            // 3) Send the file in chunks and report progress
            try (FileInputStream inF = new FileInputStream(file)) {
                byte[] buffer = new byte[4096];
                int count;
                long sent = 0;
                while ((count = inF.read(buffer)) != -1) {
                    out.write(buffer, 0, count);
                    sent += count;
                    listener.onProgress(sent, file.length());
                }
                out.flush();
            }

            // 4) Return the server's final answer (DONE)
                       // 4) Wait for DONE
            String result = in.readUTF();
            if (!result.equals("DONE")) {
                throw new TransferFailedException("Server error: " + result);
            }
            return result;
        }
    }

    // For testing from the console
    public static void main(String[] args) {
        FileClient client = new FileClient("localhost", 5000);
        File file = new File("C:\\Users\\Nowar PC\\Desktop\\pic.jpg");

        try {
            String result = client.sendFile(file, new ConsoleProgress());
            System.out.println("Server says: " + result);
        } catch (FileTransferException e) {
            System.out.println("Transfer error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Connection error: " + e.getMessage());
        }
    }
}