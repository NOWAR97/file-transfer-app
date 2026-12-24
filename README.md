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
