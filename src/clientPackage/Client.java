package clientPackage;

import java.io.*;
import java.net.*;
import java.util.Scanner;
import model.Operation;

public class Client {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 9638)) {
            System.out.println("Client connecté au serveur !");
            
    
            
            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
            Scanner sc = new Scanner(System.in);
            
            
            

            System.out.print("Entrez le premier nombre : ");
            System.out.flush();
            double op1 = sc.nextDouble();
            System.out.print("Entrez l'opérateur (+, -, *, /) : ");
            System.out.flush();
            String operateur = sc.next();
            System.out.print("Entrez le deuxième nombre : ");
            System.out.flush();
            double op2 = sc.nextDouble();

            // Création de l’objet à envoyer
            Operation operation = new Operation(op1, operateur, op2);
            oos.writeObject(operation);

            // Réception du résultat
            double resultat = (double) ois.readObject();
            System.out.println("Résultat reçu : " + resultat);

            oos.close();
            ois.close();
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
