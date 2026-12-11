import java.util.Scanner;

public class NivelAvanzadoJuego {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa el puntaje: ");
        int puntaje = sc.nextInt();
        System.out.print("Ingresa las vidas restantes: ");
        int vidas = sc.nextInt();

        if (puntaje >= 10000 && vidas > 0) {
            System.out.println("¡Felicidades! Avanzas al nivel avanzado.");
        } else {
            System.out.println("No cumples con los requisitos para avanzar de nivel.");
        }
        sc.close();
    }
}