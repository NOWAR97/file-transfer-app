# File Transfer App

A client-server application that transfers files over TCP sockets,
with a JavaFX desktop GUI and a console client.

## Features
- Multithreaded server: each client connection runs on its own thread
- Simple request/response protocol over TCP
- Files streamed in 4 KB chunks, with a 50 MB size limit
- Live transfer progress in the GUI and in the console
- Custom exceptions for invalid headers, oversized files and lost connections
- Received files are saved in a `received` folder

## How the protocol works
1. Client sends a header: `SEND|fileName|fileSize`
2. Server checks it and replies `OK` (or `ERROR|message`)
3. Client streams the file bytes
4. Server saves the file and replies `DONE`

## Project structure
src/main/java/
├── server/   FileServer, ClientHandler
├── client/   FileClient, ConsoleProgress
├── shared/   exceptions and ProgressListener
└── com/nawar/filetransfer/   JavaFX app (App, GuiProgress, SendTask)
## Tech
Java, JavaFX, TCP Sockets, Maven, NetBeans
 
## How to run
1. Open the project in NetBeans
2. Run `server/FileServer.java` (listens on port 5000)
3. Run `com/nawar/filetransfer/App.java` to open the GUI
4. Choose a file and press **Send**
 
## Screenshots
![App screenshot](screenshot.png)
