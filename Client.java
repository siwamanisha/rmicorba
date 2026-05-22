package unit8rmiandcorba;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Client {

    public static void main(String[] args) {

        try {

            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            Calculator stub = (Calculator) registry.lookup("CalculatorService");

            System.out.println("Addition: " + stub.add(13, 2));
            System.out.println("Subtraction: " + stub.subtract(13, 2));
            System.out.println("Multiplication: " + stub.multiply(13, 2));
            System.out.println("Division: " + stub.divide(13, 2));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}