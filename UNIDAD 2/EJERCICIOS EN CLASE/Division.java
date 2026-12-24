import java.util.Scanner;

public class Division {
    public static void main(String[] args) {
        try (Scanner sn = new Scanner(System.in)) {
            int dividendo, divisor, contador = 0;

            System.out.print("Ingrese el dividendo: ");
            dividendo = sn.nextInt();
            System.out.print("Ingrese el divisor: ");
            divisor = sn.nextInt();

            while (dividendo >= divisor){
                dividendo = dividendo - divisor;
                contador++;
            }

            if (contador > 0)
                System.out.println("El resultado es: " + contador+ " y el residuo es: " + dividendo);
            else
                System.out.println("No se puede dividir por cero");

            sn.close();
        }
    }
}
