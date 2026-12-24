import java.util.Scanner;

public class Promedio {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            float P_INDIVIDUAL = 0.3f;
            float P_GRUPAL = 0.3f;
            float P_EVALUACION = 0.4f;
            float n1, n2, n3, promedio;
            
            System.out.println("Cálculo de Promedio Ponderado");
            System.out.print("Ingrese Nota Individual: ");
            n1 = scanner.nextFloat();
            System.out.print("Ingrese Nota Grupal: ");
            n2 = scanner.nextFloat();
            System.out.print("Ingrese Nota de la Evaluacion: ");
            n3 = scanner.nextFloat();

            // Validacion de rangos
            if (n1 < 0 || n1 > 10 || n2 < 0 || n2 > 10 || n3 < 0 || n3 > 10) {
                System.out.println("Error: Las calificaciones deben estar entre 0 y 10.");
            } else {
                // Calculo del promedio ponderado
                promedio = (n1 * P_INDIVIDUAL) + (n2 * P_GRUPAL) + (n3 * P_EVALUACION);
                
                System.out.println("\nRESULTADO");
                System.out.println("Nota Individual: " + n1);
                System.out.println("Nota Grupal: " + n2);
                System.out.println("Nota de la Evaluacion: " + n3);
                System.out.printf("\nPromedio ponderado: %.2f\n", promedio);
                
                // Estado final
                if (promedio >= 7.0) {
                    System.out.println("El estudiante ha aprobado");
                } else {
                    System.out.println("El estudiante ha reprobado");
                }
                
                // Determinacion del nivel de desempeno
                int selector = (int) promedio;
                
                switch (selector) {
                    case 10, 9 -> System.out.println("Desempeño: Excelente");
                    case 8 -> System.out.println("Desempeño: Muy bueno");
                    case 7 -> System.out.println("Desempeño: Bueno");
                    case 6, 5 -> System.out.println("Desempeño: Regular");
                    default -> System.out.println("Desempeño: Deficiente");
                }
                
                // Mensaje adicional
                if (promedio < 7.0) {
                    System.out.println("El estudiante requiere refuerzo academico.");
                }
                if (promedio >= 9.0) {
                    System.out.println("¡Felicitaciones! Rendimiento sobresaliente.");
                    
                }
            }
        }
    }
}
