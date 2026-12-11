import java.util.Scanner;

public class ContarDigitos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa un número: ");
        int numero = Math.abs(sc.nextInt());

        int contador = 0;
        if (numero == 0) {
            contador = 1;
        } else {
            while (numero > 0) {
                numero = numero / 10;
                contador++;
            }
        }

        System.out.println("La cantidad de dígitos es: " + contador);
        sc.close();
    }
}