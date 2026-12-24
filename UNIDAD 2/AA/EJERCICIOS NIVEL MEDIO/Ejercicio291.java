import java.util.Scanner;

public class Ejercicio291 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int TAMANO_GRUPO = 5;
        float VALOR_MINIMO = 1.0f;
        float VALOR_MAXIMO = 500.0f;

        int cantidadConductores, repetirProceso, totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0, categoria, totalEsperado;
        float distanciaRecorrida, sumaParcial, sumaGeneral = 0.0f, mayorValor = -1.0f, menorValor = 501.0f, promedioGeneral;
        String clasificacionFinal;

        System.out.print("Cantidad de conductores: ");
        cantidadConductores = sc.nextInt();
        while (cantidadConductores <= 0) {
            System.out.print("Ingrese un numero mayor a 0: ");
            cantidadConductores = sc.nextInt();
        }
        totalEsperado = cantidadConductores * TAMANO_GRUPO;
        System.out.println("Se pediran " + totalEsperado + " distancias en total (" + cantidadConductores + " conductores " + TAMANO_GRUPO + " registros).");

        do {
            sumaParcial = 0.0f;
            for (int conductor = 1; conductor <= cantidadConductores; conductor++) {
                for (int registro = 1; registro <= TAMANO_GRUPO; registro++) {
                    System.out.print("[" + (totalProcesado + 1) + "/" + totalEsperado + "] Conductor " + conductor + " | Registro " + registro + " (1-500): ");
                    distanciaRecorrida = sc.nextFloat();
                    while (distanciaRecorrida < VALOR_MINIMO || distanciaRecorrida > VALOR_MAXIMO) {
                        registrosRechazados++;
                        System.out.print("Invalido (1-500). Reintente: ");
                        distanciaRecorrida = sc.nextFloat();
                    }
                    registrosValidos++;
                    totalProcesado++;
                    sumaParcial += distanciaRecorrida;
                    sumaGeneral += distanciaRecorrida;
                    if (distanciaRecorrida > mayorValor) mayorValor = distanciaRecorrida;
                    if (distanciaRecorrida < menorValor) menorValor = distanciaRecorrida;

                    if (distanciaRecorrida < 50.0f) categoria = 1;
                    else if (distanciaRecorrida < 200.0f) categoria = 2;
                    else if (distanciaRecorrida < 400.0f) categoria = 3;
                    else categoria = 4;

                    switch (categoria) {
                        case 1:
                            if (distanciaRecorrida <= 10.0f) System.out.println("-> Ruta urbana corta");
                            else System.out.println("-> Ruta corta");
                            break;
                        case 2: System.out.println("-> Ruta media"); break;
                        case 3: System.out.println("-> Ruta interprovincial"); break;
                        case 4:
                            if (distanciaRecorrida >= 450.0f) System.out.println("-> Ruta extrema");
                            else System.out.println("-> Ruta larga");
                            break;
                    }
                }
            }
            System.out.println("Parcial grupo: " + sumaParcial);
            System.out.print("Repetir (1=Si, 0=No): ");
            repetirProceso = sc.nextInt();
        } while (repetirProceso == 1);

        promedioGeneral = (registrosValidos > 0) ? (sumaGeneral / registrosValidos) : 0.0f;
        if (promedioGeneral >= 200.0f) clasificacionFinal = "Operacion de Larga Distancia";
        else if (promedioGeneral >= 50.0f) clasificacionFinal = "Operacion Intermedia";
        else clasificacionFinal = "Operacion Urbana";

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