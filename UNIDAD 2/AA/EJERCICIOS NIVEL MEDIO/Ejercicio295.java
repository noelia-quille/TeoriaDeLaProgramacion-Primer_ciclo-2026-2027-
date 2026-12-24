import java.util.Scanner;

public class Ejercicio295 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int TAMANO_GRUPO = 5;
        float VALOR_MINIMO = 0.0f;
        float VALOR_MAXIMO = 500.0f;

        int cantidadParticipantes, repetirProceso, totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0, categoria, totalEsperado;
        float puntuacion, sumaParcial, sumaGeneral = 0.0f, mayorValor = -1.0f, menorValor = 501.0f, promedioGeneral;
        String clasificacionFinal;

        System.out.print("Cantidad de participantes: ");
        cantidadParticipantes = sc.nextInt();
        while (cantidadParticipantes <= 0) {
            System.out.print("Ingrese un numero mayor a 0: ");
            cantidadParticipantes = sc.nextInt();
        }
        totalEsperado = cantidadParticipantes * TAMANO_GRUPO;
        System.out.println("Se pediran " + totalEsperado + " puntuaciones en total (" + cantidadParticipantes + " participantes " + TAMANO_GRUPO + " registros).");

        do {
            sumaParcial = 0.0f;
            for (int participante = 1; participante <= cantidadParticipantes; participante++) {
                for (int registro = 1; registro <= TAMANO_GRUPO; registro++) {
                    System.out.print("[" + (totalProcesado + 1) + "/" + totalEsperado + "] Participante " + participante + " | Registro " + registro + " (0-500): ");
                    puntuacion = sc.nextFloat();
                    while (puntuacion < VALOR_MINIMO || puntuacion > VALOR_MAXIMO) {
                        registrosRechazados++;
                        System.out.print("Invalido (0-500). Reintente: ");
                        puntuacion = sc.nextFloat();
                    }
                    registrosValidos++;
                    totalProcesado++;
                    sumaParcial += puntuacion;
                    sumaGeneral += puntuacion;
                    if (puntuacion > mayorValor) mayorValor = puntuacion;
                    if (puntuacion < menorValor) menorValor = puntuacion;

                    if (puntuacion < 125.0f) categoria = 1;
                    else if (puntuacion < 250.0f) categoria = 2;
                    else if (puntuacion < 400.0f) categoria = 3;
                    else categoria = 4;

                    switch (categoria) {
                        case 1:
                            if (puntuacion == 0.0f) System.out.println("-> Sin puntos");
                            else System.out.println("-> Desempeno inicial");
                            break;
                        case 2: System.out.println("-> Desempeno intermedio"); break;
                        case 3: System.out.println("-> Desempeno avanzado"); break;
                        case 4:
                            if (puntuacion >= 450.0f) System.out.println("-> Nivel de podio");
                            else System.out.println("-> Desempeno elite");
                            break;
                    }
                }
            }
            System.out.println("Parcial grupo: " + sumaParcial);
            System.out.print("Repetir (1=Si, 0=No): ");
            repetirProceso = sc.nextInt();
        } while (repetirProceso == 1);

        promedioGeneral = (registrosValidos > 0) ? (sumaGeneral / registrosValidos) : 0.0f;
        if (promedioGeneral >= 250.0f) clasificacionFinal = "Nivel Competitivo Alto";
        else if (promedioGeneral >= 125.0f) clasificacionFinal = "Nivel Competitivo Medio";
        else clasificacionFinal = "Nivel Competitivo Inicial";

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