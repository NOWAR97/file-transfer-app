package server;

import java.io.*;
import java.net.*;
import shared.*;

public class ClientHandler implements Runnable {

    
    private Socket socket;
    private long maxFileSize = 50 * 1024 * 1024; // 50 MB

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    public static String[] checkHeader(String header, long maxFileSize) throws FileTransferException {
        String[] parts = header.split("\\|");

        if (parts.length != 3 || !parts[0].equals("SEND")) {
            throw new InvalidProtocolException("Invalid header");
        }

        long fileSize = Long.parseLong(parts[2]);
        if (fileSize > maxFileSize) {
            throw new FileTooLargeException("File is larger than 50 MB");
        }

        return parts;
    }

    @Override
    public void run() {
        try {
            DataInputStream in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            try {
                String header = in.readUTF();
                String[] parts = checkHeader(header, maxFileSize);
                String fileName =  new File(parts[1]).getname();
                long fileSize = Long.parseLong(parts[2]);

                System.out.println("Receiving: " + fileName + " (" + fileSize + " bytes)");
                out.writeUTF("OK");

                // 3) Receive the file
                File folder = new File("received");
                folder.mkdirs();
                File outputFile = new File(folder, fileName);

                try (FileOutputStream fileOut = new FileOutputStream(outputFile)) {
                    byte[] buffer = new byte[4096];
                    long received = 0;
                    while (received < fileSize) {
                        int count = in.read(buffer);
                        if (count == -1) {
                            throw new TransferFailedException("Connection lost");
                        }
                        fileOut.write(buffer, 0, count);
                        received += count;
                    }
                }

                // 4) Done
                System.out.println("Saved: " + fileName);
                out.writeUTF("DONE");

            } catch (FileTransferException e) {
                System.out.println("Error: " + e.getMessage());
                out.writeUTF("ERROR|" + e.getMessage());
            }

            socket.close();

        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}
