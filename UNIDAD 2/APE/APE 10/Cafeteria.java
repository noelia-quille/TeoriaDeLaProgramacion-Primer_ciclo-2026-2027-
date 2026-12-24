//APE 10
import java.util.Scanner;

public class Cafeteria {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        float PRECIO_CAFE = 1.50f;
        float PRECIO_SANDWICH = 2.50f;
        float PRECIO_JUGO = 2.00f;
        int PRODUCTO_CAFE = 1;
        int PRODUCTO_SANDWICH = 2;
        int PRODUCTO_JUGO = 3;

        int cantidadClientes, tipoProducto, cantidadProductos;
        float valorPagar, totalRecaudado = 0.0f;
        String nombreCliente, nombreProducto;

        System.out.print("Cantidad de clientes: ");
        cantidadClientes = sc.nextInt();

        while (cantidadClientes <= 0) {
            System.out.print("Cantidad invalida. Ingrese al menos 1 cliente: ");
            cantidadClientes = sc.nextInt();
        }

        for (int cliente = 1; cliente <= cantidadClientes; cliente++) {
            System.out.print("\nCliente " + cliente + " - Nombre: ");
            nombreCliente = sc.next();

            System.out.print("Tipo de producto (1 = Cafe, 2 = Sandwich, 3 = Jugo natural): ");
            tipoProducto = sc.nextInt();

            while (tipoProducto < PRODUCTO_CAFE || tipoProducto > PRODUCTO_JUGO) {
                System.out.print("Error: Producto invalido. Ingrese 1, 2 o 3: ");
                tipoProducto = sc.nextInt();
            }

            System.out.print("Cantidad de productos: ");
            cantidadProductos = sc.nextInt();

            while (cantidadProductos <= 0) {
                System.out.print("Error: La cantidad debe ser mayor a 0. Ingrese nuevamente: ");
                cantidadProductos = sc.nextInt();
            }

            switch (tipoProducto) {
            case 1:
                valorPagar = cantidadProductos * PRECIO_CAFE;
                nombreProducto = "Cafe";
                break;
            case 2:
                valorPagar = cantidadProductos * PRECIO_SANDWICH;
                nombreProducto = "Sandwich";
                break;
            default:
                valorPagar = cantidadProductos * PRECIO_JUGO;
                nombreProducto = "Jugo natural";
                break;
            }

            totalRecaudado = totalRecaudado + valorPagar;
            System.out.println("Cliente: " + nombreCliente);
            System.out.println("Producto: " + nombreProducto);
            System.out.println("Cantidad: " + cantidadProductos);
            System.out.printf("Valor a pagar: $%.2f%n", valorPagar);
        }

        System.out.printf("%nTotal recaudado: $%.2f%n", totalRecaudado);
        sc.close();
    }
}