import java.util.Scanner;

public class Diez {
    public static void main(String[] args) {
        int TABLA = 10;
        int i;
        int resultado = 0;

        try (Scanner scanner = new Scanner(System.in)) {
            
            System.out.println("Ingrese un numero entero:");
            i = scanner.nextInt();

            for(i = 1; i <= TABLA; i++) {
                resultado = TABLA * i;
            }

            System.out.println("El resultado de multiplicar " +TABLA+ " por " +i+ " es: " +resultado);
        }
    }
}
