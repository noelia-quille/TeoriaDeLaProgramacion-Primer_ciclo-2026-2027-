import java.util.Scanner;

public class Ejercicio290 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int TAMANO_GRUPO = 5;
        float VALOR_MINIMO = 10.0f;
        float VALOR_MAXIMO = 2000.0f;

        int cantidadOperarios, repetirProceso, totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0, categoria, totalEsperado;
        float produccion, sumaParcial, sumaGeneral = 0.0f, mayorValor = -1.0f, menorValor = 2001.0f, promedioGeneral;
        String clasificacionFinal;

        System.out.print("Cantidad de operarios: ");
        cantidadOperarios = sc.nextInt();
        while (cantidadOperarios <= 0) {
            System.out.print("Ingrese un numero mayor a 0: ");
            cantidadOperarios = sc.nextInt();
        }
        totalEsperado = cantidadOperarios * TAMANO_GRUPO;
        System.out.println("Se pediran " + totalEsperado + " registros de produccion en total (" + cantidadOperarios + " operarios " + TAMANO_GRUPO + " registros).");

        do {
            sumaParcial = 0.0f;
            for (int operario = 1; operario <= cantidadOperarios; operario++) {
                for (int registro = 1; registro <= TAMANO_GRUPO; registro++) {
                    System.out.print("[" + (totalProcesado + 1) + "/" + totalEsperado + "] Operario " + operario + " | Registro " + registro + " (10-2000): ");
                    produccion = sc.nextFloat();
                    while (produccion < VALOR_MINIMO || produccion > VALOR_MAXIMO) {
                        registrosRechazados++;
                        System.out.print("Invalido (10-2000). Reintente: ");
                        produccion = sc.nextFloat();
                    }
                    registrosValidos++;
                    totalProcesado++;
                    sumaParcial += produccion;
                    sumaGeneral += produccion;
                    if (produccion > mayorValor) mayorValor = produccion;
                    if (produccion < menorValor) menorValor = produccion;

                    if (produccion < 500.0f) categoria = 1;
                    else if (produccion < 1200.0f) categoria = 2;
                    else if (produccion < 1700.0f) categoria = 3;
                    else categoria = 4;

                    switch (categoria) {
                        case 1:
                            if (produccion <= 20.0f) System.out.println("-> Produccion minima");
                            else System.out.println("-> Produccion baja");
                            break;
                        case 2: System.out.println("-> Produccion estandar"); break;
                        case 3: System.out.println("-> Produccion alta"); break;
                        case 4:
                            if (produccion >= 1850.0f) System.out.println("-> Produccion record");
                            else System.out.println("-> Produccion optima");
                            break;
                    }
                }
            }
            System.out.println("Parcial grupo: " + sumaParcial);
            System.out.print("Repetir (1=Si, 0=No): ");
            repetirProceso = sc.nextInt();
        } while (repetirProceso == 1);

        promedioGeneral = (registrosValidos > 0) ? (sumaGeneral / registrosValidos) : 0.0f;
        if (promedioGeneral >= 1200.0f) clasificacionFinal = "Eficiencia Alta";
        else if (promedioGeneral >= 500.0f) clasificacionFinal = "Eficiencia Media";
        else clasificacionFinal = "Eficiencia Baja";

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