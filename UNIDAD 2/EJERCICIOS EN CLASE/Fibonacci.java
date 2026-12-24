// S = 1!/1 + 3!/1 - 5!/2 - 7!/3 . . . . . . .
// String Builder
// Desacoplar codigos

import java.util.Scanner;

public class Fibonacci {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingresa la posicion que deseas calcular dentro de la secuencia de Fibonacci: ");
            int n = sc.nextInt();

            if (n <= 0) {
                System.out.println("Por favor ingresa un numero entero positivo.");
                return;
            }

            // Variables para la secuencia de Fibonacci
            double fibAnterior = 0;
            double fibActual = 1;
            StringBuilder secuencia = new StringBuilder();

            for (int i = 1; i <= n; i++) {
                // Numerador impar: Se usa la fórmula (2 * i - 1)
                int num = 2 * i - 1;

                // Denominador
                double den;
                if (i == 1) {
                    den = 1;
                    } else {
                    double siguienteFib = fibAnterior + fibActual;
                    fibAnterior = fibActual;
                    fibActual = siguienteFib;
                    den = fibActual;
                }

                // Signo alternante
                int signo = (i % 2 != 0) ? 1 : -1;

                String charSigno = (i == 1) ? "" : (signo > 0 ? " + " : " - ");
                secuencia.append(charSigno)
                        .append(String.format("%d / %.0f", num, den));
            }

            System.out.println(secuencia + "\nFibonacci en la posicion " + n + ": " + String.format("%.0f", fibActual));
            sc.close();
        }
    }
}