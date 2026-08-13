
import java.net.*;
import java.util.*;
import java.io.*;


/**
 * server
 */
class Server extends Thread{

    //Here we dclare the client connections list
    private ArrayList<ConnectionHandler> connection = new ArrayList<>();
    //Here we declare the ServerSocket
    private ServerSocket serverSocket;
    //The is running boolean
    private boolean isRunning = true;

    @Override
    public void run(){
        try{
           
            serverSocket = new ServerSocket(5000);
            System.out.println("Server is Running..!");


            while(isRunning){
                //Here we accept connections from clients
                Socket client = serverSocket.accept();
                // Here we handle the client connections
                ConnectionHandler handler = new ConnectionHandler(client);
                Thread t1 = new Thread(handler);
                t1.start();
                connection.add(handler);
                
        }

        }catch(IOException e){
            System.out.println("Server Thread 1 " + e.getMessage());
        }
    }

    public void broadcastMessage(String message){
        //Here is the broadcast method for broadcasting messages to all connected clients
        for(ConnectionHandler handler: connection){
            if(handler != null){
                    handler.sendMessage(message);
            }
        }
    }

    public void shutdown(){
        try{
            isRunning= false;
            if(!serverSocket.isClosed()){
                serverSocket.close();
            }
            for(ConnectionHandler handler: connection){
                if(handler != null){
                    handler.sendMessage("Server is shutting down..!");
                }
            }

        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }


    class ConnectionHandler implements Runnable{

        //Here we declare the client
        private Socket client;
        //Here we declare the bufferreader for reading data from the server
        private BufferedReader in;
        //The PrintWriter for sending data to the server
        private PrintWriter out;
        String nickname;

        public ConnectionHandler(Socket client){
            this.client = client;
        }


        @Override
        public void run(){
            try{
                //Here we initialize the PrintWriter and BufferedReader for reading and writing data to the server
                out = new PrintWriter(client.getOutputStream(),true);
                in = new BufferedReader(new InputStreamReader(client.getInputStream()));
                //Here we send a message to the client
                out.println("Please enter your nickname: ");
                //Here we read in the message
                nickname = in.readLine();
                System.out.println(nickname + " Connected..!");
                //here we broadcast the message to all connected clients
                broadcastMessage(nickname + " has joined the chat..!");
                String message;

                while((message = in.readLine()) != null){
                    if(message.startsWith("/nick")){
                        String[] tokens = message.split(" ", 2);
                        if(tokens.length > 1){
                            broadcastMessage(nickname + " changed their name to " + tokens[1]);
                            nickname = tokens[1];
                        }else{
                            out.println("Please enter a valid name..!");
                        }
                    }else if (message.startsWith("/quit")){
                        broadcastMessage(nickname + " has left the chat..!");
                        shutdown();
                        
                    }else{
                        broadcastMessage(nickname + ": " + message);
                        
                    }
                 }

            }catch(IOException e){
                System.out.println("Server Thread "+e.getMessage());
            } 
        }

        public void sendMessage(String message){
            out.println(message);
        }

        public void shutdown(){
            try{
            
                in.close();
                out.close();
                if(!client.isClosed()){
                    client.close();
                }
                }catch(IOException e){
                    System.out.println(e.getMessage());
                }

        }
    }


}


public class server {
   
    public static void main(){
        Server server = new Server();
        server.start();
        
    }
}
