import java.util.Scanner;

public class NumeroPositivoPar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa un número: ");
        int numero = sc.nextInt();

        if (numero > 0 && numero % 2 == 0) {
            System.out.println("El número es positivo y par.");
        } else {
            System.out.println("El número no cumple con ser positivo y par.");
        }
        sc.close();
    }
}