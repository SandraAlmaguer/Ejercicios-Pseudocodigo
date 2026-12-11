import java.util.Scanner;

public class ClasificacionTriangulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa el lado 1: ");
        double lado1 = sc.nextDouble();
        System.out.print("Ingresa el lado 2: ");
        double lado2 = sc.nextDouble();
        System.out.print("Ingresa el lado 3: ");
        double lado3 = sc.nextDouble();

        if (lado1 <= 0 || lado2 <= 0 || lado3 <= 0) {
            System.out.println("Error: Los lados deben ser mayores que cero.");
        } else if (lado1 == lado2 && lado2 == lado3) {
            System.out.println("El triángulo es Equilátero.");
        } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
            System.out.println("El triángulo es Isósceles.");
        } else {
            System.out.println("El triángulo es Escaleno.");
        }
        sc.close();
    }
}