package serverPackage;

import java.io.*;
import java.net.*;
import model.Operation;

public class Server {
    public static void main(String[] args) {
        final int port = 9633;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveur en attente de connexion sur le port " + port + "...");
            Socket socket = serverSocket.accept();
            System.out.println("Client connecté : " + socket.getInetAddress());

            // Lecture de l objet
           
            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());

            
            // Réception de l’objet envoyé par le client
            Operation operation = (Operation) ois.readObject();
            System.out.println("Opération reçue : " + operation.toString());

   
            
            // Calcul du résultat
            double resultat = calculer(operation);
            System.out.println("Résultat envoyé : " + resultat);

            // Envoi du résultat
            oos.writeObject(resultat);

            ois.close();
            oos.close();
            socket.close();
            System.out.println("Serveur terminé.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static double calculer(Operation op) {
        double a = op.getOperande1();
        double b = op.getOperande2();
        switch (op.getOperateur()) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return (b != 0) ? a / b : Double.NaN;
            default: return 0;
        }
    }
}

