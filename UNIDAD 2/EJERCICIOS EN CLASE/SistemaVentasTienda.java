/*
import java.util.Scanner;
public class Supermercado {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String cliente;
            String codigo;
            String producto;
            String ejecutar = "si";
            int option = 0;
            int cantidad;
            int ventasProcesadas = 0;
            float total = 0.0f;

            while (ejecutar = "si") {
                System.out.println("Ingrese el nombre del cliente: ");
                cliente = scanner.next();

                System.out.println("Para ingresar un producto escriba 0, de lo contrario escriba 1");
                option = scanner.next();

                while (option.equals("si")) {
                    System.out.println("Ingrese el nombre del producto: ");
                    producto = scanner.next();
                    System.out.println("Ingrese el código de venta del producto: ");
                    codigo = scanner.next();
                    System.out.println("Ingrese el número de productos del mismo tipo que desea comprar: ");
                    cantidad = scanner.nextInt();
                    System.out.println("Ingrese el precio del producto: ");
                    float precio = scanner.nextFloat();

                    total += precio * cantidad;
                    ventasProcesadas += cantidad;

                    System.out.println("Para ingresar otro producto escriba 0, de lo contrario escriba 1"");
                    option = scanner.next();
                }
            }
        }
                }
                }
*/

import java.util.ArrayList;
import java.util.Scanner;

public class SistemaVentasTienda {

    static class ItemVenta {
        String producto;
        int cantidad;
        double precioUnitario;
        double precioTotal;

        ItemVenta(String producto, int cantidad, double precioUnitario) {
            this.producto = producto;
            this.cantidad = cantidad;
            this.precioUnitario = precioUnitario;
            this.precioTotal = cantidad * precioUnitario;
        }
    }

    static class Venta {
        String codigo;
        String cliente;
        ArrayList<ItemVenta> items = new ArrayList<>();
        double totalVenta = 0;

        Venta(String codigo, String cliente) {
            this.codigo = codigo;
            this.cliente = cliente;
        }

        void agregarItem(String producto, int cantidad, double precioUnitario) {
            ItemVenta item = new ItemVenta(producto, cantidad, precioUnitario);
            items.add(item);
            totalVenta += item.precioTotal;
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        ArrayList<Venta> ventasDelDia = new ArrayList<>();
        double totalDia = 0;

        while (true) {
            System.out.print("\nIngrese el codigo de la venta (o 'fin' para finalizar): ");
            String codigo = sc.nextLine().trim();

            if (codigo.equalsIgnoreCase("fin")) {
                break;
            }

            System.out.print("Nombre del cliente: ");
            String cliente = sc.nextLine().trim();

            Venta venta = new Venta(codigo, cliente);

            while (true) {
                System.out.print("  Nombre del producto vendido: ");
                String producto = sc.nextLine().trim();

                System.out.print("  Cantidad unitaria: ");
                int cantidad = Integer.parseInt(sc.nextLine().trim());

                System.out.print("  Precio unitario: ");
                double precioUnitario = Double.parseDouble(sc.nextLine().trim());

                venta.agregarItem(producto, cantidad, precioUnitario);
                System.out.printf("  Precio total del producto: %.2f%n", cantidad * precioUnitario);

                System.out.print("  ¿Desea agregar otro producto a esta venta? (s/n): ");
                String otro = sc.nextLine().trim();
                if (!otro.equalsIgnoreCase("s")) {
                    break;
                }
            }

            System.out.printf("Total de la venta (%s): %.2f%n", venta.codigo, venta.totalVenta);
            ventasDelDia.add(venta);
            totalDia += venta.totalVenta;
        }

        System.out.println("\n==========================================");
        System.out.println("        REPORTE FINAL DE VENTAS");
        System.out.println("==========================================");

        for (Venta v : ventasDelDia) {
            System.out.println("Codigo de venta: " + v.codigo);
            System.out.println("Cliente: " + v.cliente);
            System.out.println("Productos:");
            for (ItemVenta item : v.items) {
                System.out.printf("  - %s | Cant: %d | P. Unit: %.2f | Total: %.2f%n",
                        item.producto, item.cantidad, item.precioUnitario, item.precioTotal);
            }
            System.out.printf("Total de la venta: %.2f%n", v.totalVenta);
            System.out.println("------------------------------------------");
        }

        System.out.println("Cantidad de ventas procesadas: " + ventasDelDia.size());
        System.out.printf("Total de las ventas del dia: %.2f%n", totalDia);
        }
    }
}
