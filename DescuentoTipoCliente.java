import java.util.Scanner;

public class DescuentoTipoCliente {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa el tipo de cliente (1, 2 o 3): ");
        int tipoCliente = sc.nextInt();
        System.out.print("Ingresa el monto de compra: ");
        double montoCompra = sc.nextDouble();

        switch (tipoCliente) {
            case 1: {
                double descuento = montoCompra * 0.10;
                double total = montoCompra - descuento;
                System.out.println("Descuento aplicado: " + descuento);
                System.out.println("Total a pagar: " + total);
                break;
            }
            case 2: {
                double descuento = montoCompra * 0.15;
                double total = montoCompra - descuento;
                System.out.println("Descuento aplicado: " + descuento);
                System.out.println("Total a pagar: " + total);
                break;
            }
            case 3: {
                double descuento = montoCompra * 0.20;
                double total = montoCompra - descuento;
                System.out.println("Descuento aplicado: " + descuento);
                System.out.println("Total a pagar: " + total);
                break;
            }
            default:
                System.out.println("Error: Tipo de cliente no válido.");
                break;
        }
        sc.close();
    }
}