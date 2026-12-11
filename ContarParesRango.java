import java.util.Scanner;

public class ContarParesRango {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa el primer número: ");
        int num1 = sc.nextInt();
        System.out.print("Ingresa el segundo número: ");
        int num2 = sc.nextInt();

        while (num2 <= num1) {
            System.out.println("Error: El segundo número debe ser mayor que el primero.");
            System.out.print("Ingresa el primer número: ");
            num1 = sc.nextInt();
            System.out.print("Ingresa el segundo número: ");
            num2 = sc.nextInt();
        }

        int contadorPares = 0;
        for (int i = num1; i <= num2; i++) {
            if (i % 2 == 0) {
                contadorPares++;
            }
        }

        System.out.println("Cantidad de números pares en el rango: " + contadorPares);
        sc.close();
    }
}