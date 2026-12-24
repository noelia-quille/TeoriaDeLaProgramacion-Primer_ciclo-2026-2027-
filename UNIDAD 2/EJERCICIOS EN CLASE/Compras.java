import java.util.Scanner;

public class Compras {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int productos = 0;
            float total = 0.0f;
            int option;
            float DESCUENTO = 0.95f;

            System.out.println("Presione 1 para iniciar el programa: ");
            option = scanner.nextInt();

            while (option == 1) {
                System.out.println("Ingrese el precio del producto: ");
                total = total + scanner.nextFloat();
                productos++;           
                    
                System.out.println("Presione 1 para agregar otro producto, de lo contrario presione 0: ");
                option = scanner.nextInt();
            } 

        if (total >= 100.0);
        total = total * DESCUENTO;
        
        System.out.println("Debe pagar: $" +total);
        System.out.println("El número de productos comprados es: " +productos);
        }
     }
}