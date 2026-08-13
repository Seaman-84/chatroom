# Java ChatRoom Project

A simple **multithreaded client-server chat application built in Java**.

The project demonstrates how multiple clients can connect to a central server and communicate through network sockets. Each connected client is handled independently using Java threads.

## Features

* Client-server architecture
* Multiple clients can connect to the server
* Multithreaded client handling
* Real-time message communication
* TCP socket communication
* `BufferedReader` for receiving messages
* `PrintWriter` for sending messages
* Separate client and server programs
* Console-based interface

## Project Structure

```text
JavaChatRoomProject/
│
├── chatroom/
│   └── src/
│       └── centralserver/
│           │
│           ├── server.java
│           │
│           └── client/
│               └── ClientSide.java
│
└── README.md
```

> The exact file structure may change as the project develops.

## How It Works

The application uses a **central server** to manage communication between clients.

```text
             ┌───────────────┐
             │     SERVER    │
             │               │
             │  Central Hub  │
             └───────┬───────┘
                     │
          ┌──────────┼──────────┐
          │          │          │
          ▼          ▼          ▼
      Client 1    Client 2    Client 3
```

When a client connects:

1. The client creates a socket connection to the server.
2. The server accepts the connection.
3. The server creates a separate thread for the client.
4. The client can send messages to the server.
5. The server receives and processes the messages.
6. Messages can then be distributed to other connected clients.

## Technologies Used

* **Java**
* Java `Socket`
* Java `ServerSocket`
* Java `BufferedReader`
* Java `PrintWriter`
* Java Threads
* TCP/IP networking

## Requirements

Before running the project, make sure Java is installed.

Check your Java installation:

```bash
java -version
```

Check the Java compiler:

```bash
javac -version
```

## Running the Server

Compile the server:

```bash
javac server.java
```

Then start it:

```bash
java server
```

The server should start listening for incoming client connections.

## Running a Client

Compile the client:

```bash
javac ClientSide.java
```

Then start the client:

```bash
java ClientSide
```

Run the client again in another terminal to connect additional users.

For example:

```text
Terminal 1 → Server
Terminal 2 → Client 1
Terminal 3 → Client 2
Terminal 4 → Client 3
```

## Multithreading

The server uses threads so that one connected client does not block communication with other clients.

Conceptually:

```text
Server
  │
  ├── Client 1 → Thread 1
  │
  ├── Client 2 → Thread 2
  │
  ├── Client 3 → Thread 3
  │
  └── Client 4 → Thread 4
```

Each client gets its own execution path.

This allows multiple clients to communicate with the server at approximately the same time.

## Networking

The application uses Java TCP sockets.

The server uses:

```java
ServerSocket
```

to listen for incoming connections.

Clients use:

```java
Socket
```

to connect to the server.

Communication is then handled using input and output streams.

## Example

A client might send:

```text
Hello everyone!
```

The server receives the message and can distribute it to the other connected clients.

The result can look like:

```text
Client 1: Hello everyone!

Client 2: Hello!

Client 3: Good morning!
```

## Project Goals

This project was created to practice:

* Java networking
* Socket programming
* Client-server architecture
* Multithreading
* Input/output streams
* Managing multiple connections
* Building real-time communication systems

## Future Improvements

Possible future versions of the project could include:

* Usernames
* Private messaging
* Chat rooms
* Message timestamps
* Server-side logging
* Client connection notifications
* Disconnect notifications
* Password authentication
* Graphical user interface
* Message history
* File transfer
* Encryption
* Online/offline user status

## Learning Purpose

This project is primarily an educational project designed to understand how real-time network applications work.

It provides a foundation for more advanced applications such as:

* Messaging applications
* Multiplayer games
* Network management systems
* Distributed applications
* Real-time collaboration tools

## Author

**Seaman Maanya**

Built as part of a Java programming and networking project.

---

## License

This project is available for educational and personal use.
