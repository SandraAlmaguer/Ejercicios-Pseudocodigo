import java.util.Scanner;

public class MultiplosSieteOnce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 50; i++) {
            System.out.print("Ingresa el número " + i + ": ");
            int numero = sc.nextInt();

            if (numero % 7 == 0 && numero % 11 == 0) {
                System.out.println("SEVENELEVEN");
            } else if (numero % 7 == 0) {
                System.out.println("SEVEN");
            } else if (numero % 11 == 0) {
                System.out.println("ELEVEN");
            } else {
                System.out.println(numero);
            }
        }
        sc.close();
    }
}