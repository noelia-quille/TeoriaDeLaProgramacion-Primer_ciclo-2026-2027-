import java.util.Scanner;

public class Ejercicio286 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int TAMANO_GRUPO = 5;
        float VALOR_MINIMO = 0.0f;
        float VALOR_MAXIMO = 100.0f;

        int cantidadEstudiantes, repetirProceso, totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0, categoria, totalEsperado;
        float promedio, sumaParcial, sumaGeneral = 0.0f, mayorValor = -1.0f, menorValor = 101.0f, promedioGeneral;
        String clasificacionFinal;

        System.out.print("Cantidad de estudiantes: ");
        cantidadEstudiantes = sc.nextInt();
        while (cantidadEstudiantes <= 0) {
            System.out.print("Ingrese un numero mayor a 0: ");
            cantidadEstudiantes = sc.nextInt();
        }
        totalEsperado = cantidadEstudiantes * TAMANO_GRUPO;
        System.out.println("Se pediran " + totalEsperado + " notas en total (" + cantidadEstudiantes + " estudiantes " + TAMANO_GRUPO + " registros).");

        do {
            sumaParcial = 0.0f;
            for (int estudiante = 1; estudiante <= cantidadEstudiantes; estudiante++) {
                for (int registro = 1; registro <= TAMANO_GRUPO; registro++) {
                    System.out.print("[" + (totalProcesado + 1) + "/" + totalEsperado + "] Estudiante " + estudiante + " | Registro " + registro + " (0-100): ");
                    promedio = sc.nextFloat();
                    while (promedio < VALOR_MINIMO || promedio > VALOR_MAXIMO) {
                        registrosRechazados++;
                        System.out.print("Invalido (0-100). Reintente: ");
                        promedio = sc.nextFloat();
                    }
                    registrosValidos++;
                    totalProcesado++;
                    sumaParcial += promedio;
                    sumaGeneral += promedio;
                    if (promedio > mayorValor) mayorValor = promedio;
                    if (promedio < menorValor) menorValor = promedio;

                    if (promedio < 60.0f) categoria = 1;
                    else if (promedio < 80.0f) categoria = 2;
                    else if (promedio < 90.0f) categoria = 3;
                    else categoria = 4;

                    switch (categoria) {
                        case 1:
                            if (promedio < 40.0f) System.out.println("-> Deficiente critico");
                            else System.out.println("-> Deficiente");
                            break;
                        case 2: System.out.println("-> Regular"); break;
                        case 3: System.out.println("-> Bueno"); break;
                        case 4:
                            if (promedio >= 95.0f) System.out.println("-> Excelente con honores");
                            else System.out.println("-> Excelente");
                            break;
                    }
                }
            }
            System.out.println("Parcial grupo: " + sumaParcial);
            System.out.print("Repetir (1=Si, 0=No): ");
            repetirProceso = sc.nextInt();
        } while (repetirProceso == 1);

        promedioGeneral = (registrosValidos > 0) ? (sumaGeneral / registrosValidos) : 0.0f;
        if (promedioGeneral >= 80.0f) clasificacionFinal = "Rendimiento Alto";
        else if (promedioGeneral >= 60.0f) clasificacionFinal = "Rendimiento Aceptable";
        else clasificacionFinal = "Rendimiento Bajo";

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