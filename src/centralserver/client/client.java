package centralserver.client;

import java.io.*;
import java.net.*;
import java.util.*;

class ClientSide implements Runnable {
    //Here we declare the BufferedReader and PrintWriter for reading and writing messages
    private BufferedReader in;
    private PrintWriter out;
    //Here we declare the Socket for connecting to the server
    private Socket clientSocket;
    private boolean done = false;


    @Override
    public void run(){
        try{

            //Here we connect to the server
            clientSocket = new Socket("localhost", 5000);
            System.out.println("Connected..!");

            //Here we initialize the BufferedReader and PrintWriter for reading and writing messages
            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            out = new PrintWriter(clientSocket.getOutputStream(), true);

            String message;
            //Here we create a new thread for handling input from the user
            InputHandler inputHandler = new InputHandler();
            Thread t1 = new Thread(inputHandler);
            t1.start();

            while(!done && (message = in.readLine()) != null){
                System.out.println(message);
                
            }

        }catch(IOException e){
            System.out.println("First Thread "+ e.getMessage());
        }
    }

    public void shutdown(){
        done = true;
        try{
            in.close();
            out.close();
            if(!clientSocket.isClosed()){
                clientSocket.close();
            }else{

            }

        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    

    class InputHandler implements Runnable{
        @Override
        public void run(){
            try{
            
                BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
                String message;

                while(!done && (message = reader.readLine()) != null){
                    
                    if(message.equals("/quit")){
                        done = true;
                        shutdown();
                    }else{
                    //sending the message to the server
                    out.println(message);

                    }
                    
                }

            }catch(IOException e){
                System.out.println("Second Thread "+e.getMessage());
            }
        }
    }



}


public class client {
    public static void main(){
        ClientSide client = new ClientSide();
        Thread t1 = new Thread(client);
        t1.start();
        
    }
    
}