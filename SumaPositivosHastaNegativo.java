import java.util.Scanner;

public class SumaPositivosHastaNegativo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int suma = 0;

        System.out.print("Ingresa un número (negativo para terminar): ");
        int numero = sc.nextInt();

        while (numero >= 0) {
            suma += numero;
            System.out.print("Ingresa otro número (negativo para terminar): ");
            numero = sc.nextInt();
        }

        System.out.println("La suma total de los números positivos es: " + suma);
        sc.close();
    }
}