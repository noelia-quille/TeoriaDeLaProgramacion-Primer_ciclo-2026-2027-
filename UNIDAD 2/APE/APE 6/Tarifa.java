import java.util.Scanner;

public class Tarifa {
    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            float TARIFA_BASE = 2.0f;
            float COSTO_KM = 1.0f;
            float COSTO_MIN = 0.25f;
            float FACTOR_UBER = 1.2f;
            float FACTOR_LUJO = 2.0f;
            float FACTOR_DEMANDA_ALTA = 1.5f;
            float distancia, tiempo, tarifa;
            char servicio;
            char demanda;
            int hora;
            int contador = 0;
            int residuo = 0;
            
            System.out.print("Ingrese la distancia en kilómetros: ");
            distancia = scanner.nextFloat();
            System.out.print("Ingrese el tiempo en horas: ");
            tiempo = scanner.nextFloat();
            System.out.print("Ingrese el servicio (U para Uber, L para Lujo): ");
            servicio = scanner.next().charAt(0);
            System.out.print("Ingrese la demanda (A para alta, N para normal): ");
            demanda = scanner.next().charAt(0);
            System.out.print("Ingrese la hora (0-23): ");
            hora = scanner.nextInt();
            
            // Validar que los datos sean positivos mayores que cero y la hora este entre 0 y 23
            if ((distancia > 0) && (tiempo > 0) && (hora >= 0) && (hora <= 23)) {
                contador = contador + 1;
                tarifa = TARIFA_BASE + (distancia * COSTO_KM) + (tiempo * COSTO_MIN);
                
                switch (Character.toUpperCase(servicio)) {
                    case 'U' -> {
                        tarifa = tarifa * FACTOR_UBER;  //Uber
                        contador = contador + 1;
                    }
                    case 'L' -> {
                        tarifa = tarifa * FACTOR_LUJO;  //Lujo
                        contador = contador + 1;
                    }
                }
                
                //Demanda Alta
                if (demanda == 'A') {
                    tarifa = tarifa * FACTOR_DEMANDA_ALTA;
                    contador = contador + 1;
                } 
                else if (demanda == 'N') {
                    //Demanda Normal
                    residuo = hora % 6;
                    contador = contador + 1;
                }
                
                System.out.println("Operacion realizada: Calculo de tarifa de transporte privado");
                System.out.println("Tarifa total: " + tarifa);
                System.out.println("Residuo de division adicional (hora % 6): " + residuo);
                System.out.println("Operaciones realizadas: " + contador);
                
            } else {
                System.out.println("Error: Distancia, tiempo u hora invalidos.");
            }
        }
    }
}