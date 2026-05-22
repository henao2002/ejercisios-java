package co.edu.uniremington;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            System.out.println("=== SISTEMA DE BIBLIOTECA ===");

            System.out.print("Ingresa el nombre del libro prestado: ");
            String libroInput = scanner.nextLine();

            System.out.print("Ingresa los días de retraso en la entrega: ");
            int diasInput = scanner.nextInt();

            Prestamo = new Prestamo(libroInput, diasInput);

            System.out.println("\n=================================");
            System.out.println("Libro penalizado: " + miPrestamo());
            System.out.println("Días de retraso registrados: " + miPrestamo());
            System.out.println("Total multa a pagar: $" + miPrestamo() + " COP");
            System.out.println("=================================");

        }
    }
}