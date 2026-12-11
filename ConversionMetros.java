import java.util.Scanner;

public class ConversionMetros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa la longitud en metros: ");
        double metros = sc.nextDouble();

        System.out.println("Seleccione opción: 1. Kilómetros, 2. Centímetros, 3. Milímetros, 4. Pulgadas");
        int opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                System.out.println(metros + " m son " + (metros / 1000) + " km");
                break;
            case 2:
                System.out.println(metros + " m son " + (metros * 100) + " cm");
                break;
            case 3:
                System.out.println(metros + " m son " + (metros * 1000) + " mm");
                break;
            case 4:
                System.out.println(metros + " m son " + (metros * 39.3701) + " pulgadas");
                break;
            default:
                System.out.println("Error: Opción no válida.");
                break;
        }
        sc.close();
    }
}