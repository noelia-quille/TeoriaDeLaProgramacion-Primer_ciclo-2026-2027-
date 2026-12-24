import java.util.Scanner;

public class Ejercicio294 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int TAMANO_GRUPO = 5;
        float VALOR_MINIMO = 1.0f;
        float VALOR_MAXIMO = 100.0f;

        int cantidadPacientes, repetirProceso, totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0, categoria, totalEsperado;
        float nivelPrioridad, sumaParcial, sumaGeneral = 0.0f, mayorValor = -1.0f, menorValor = 101.0f, promedioGeneral;
        String clasificacionFinal;

        System.out.print("Cantidad de pacientes: ");
        cantidadPacientes = sc.nextInt();
        while (cantidadPacientes <= 0) {
            System.out.print("Ingrese un numero mayor a 0: ");
            cantidadPacientes = sc.nextInt();
        }
        totalEsperado = cantidadPacientes * TAMANO_GRUPO;
        System.out.println("Se pediran " + totalEsperado + " registros de prioridad en total (" + cantidadPacientes + " pacientes " + TAMANO_GRUPO + " registros).");

        do {
            sumaParcial = 0.0f;
            for (int paciente = 1; paciente <= cantidadPacientes; paciente++) {
                for (int registro = 1; registro <= TAMANO_GRUPO; registro++) {
                    System.out.print("[" + (totalProcesado + 1) + "/" + totalEsperado + "] Paciente " + paciente + " | Registro " + registro + " (1-100): ");
                    nivelPrioridad = sc.nextFloat();
                    while (nivelPrioridad < VALOR_MINIMO || nivelPrioridad > VALOR_MAXIMO) {
                        registrosRechazados++;
                        System.out.print("Invalido (1-100). Reintente: ");
                        nivelPrioridad = sc.nextFloat();
                    }
                    registrosValidos++;
                    totalProcesado++;
                    sumaParcial += nivelPrioridad;
                    sumaGeneral += nivelPrioridad;
                    if (nivelPrioridad > mayorValor) mayorValor = nivelPrioridad;
                    if (nivelPrioridad < menorValor) menorValor = nivelPrioridad;

                    if (nivelPrioridad < 25.0f) categoria = 1;
                    else if (nivelPrioridad < 50.0f) categoria = 2;
                    else if (nivelPrioridad < 80.0f) categoria = 3;
                    else categoria = 4;

                    switch (categoria) {
                        case 1:
                            if (nivelPrioridad <= 10.0f) System.out.println("-> Atencion leve");
                            else System.out.println("-> Prioridad baja");
                            break;
                        case 2: System.out.println("-> Prioridad moderada"); break;
                        case 3: System.out.println("-> Prioridad alta"); break;
                        case 4:
                            if (nivelPrioridad >= 95.0f) System.out.println("-> Emergencia critica");
                            else System.out.println("-> Emergencia");
                            break;
                    }
                }
            }
            System.out.println("Parcial grupo: " + sumaParcial);
            System.out.print("Repetir (1=Si, 0=No): ");
            repetirProceso = sc.nextInt();
        } while (repetirProceso == 1);

        promedioGeneral = (registrosValidos > 0) ? (sumaGeneral / registrosValidos) : 0.0f;
        if (promedioGeneral >= 50.0f) clasificacionFinal = "Triage de Alta Urgencia";
        else if (promedioGeneral >= 25.0f) clasificacionFinal = "Triage Moderado";
        else clasificacionFinal = "Triage Leve";

        System.out.println("Total: " + totalProcesado);
        System.out.println("Validos: " + registrosValidos);
        System.out.println("Rechazados: " + registrosRechazados);
        System.out.println("Promedio: " + promedioGeneral);
        System.out.println("Mayor: " + mayorValor);
        System.out.println("Menor: " + menorValor);
        System.out.println("Final: " + clasificacionFinal);
        sc.close();
    }
}