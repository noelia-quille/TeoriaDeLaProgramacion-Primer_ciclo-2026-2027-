import java.util.Scanner;

public class Ejercicio296 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int TAMANO_GRUPO = 5;
        float VALOR_MINIMO = 1.0f;
        float VALOR_MAXIMO = 30.0f;

        int cantidadHuespedes, repetirProceso, totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0, categoria, totalEsperado;
        float nochesReservadas, sumaParcial, sumaGeneral = 0.0f, mayorValor = -1.0f, menorValor = 31.0f, promedioGeneral;
        String clasificacionFinal;

        System.out.print("Cantidad de huespedes: ");
        cantidadHuespedes = sc.nextInt();
        while (cantidadHuespedes <= 0) {
            System.out.print("Ingrese un numero mayor a 0: ");
            cantidadHuespedes = sc.nextInt();
        }
        totalEsperado = cantidadHuespedes * TAMANO_GRUPO;
        System.out.println("Se pediran " + totalEsperado + " reservaciones en total (" + cantidadHuespedes + " huespedes " + TAMANO_GRUPO + " registros).");

        do {
            sumaParcial = 0.0f;
            for (int huesped = 1; huesped <= cantidadHuespedes; huesped++) {
                for (int registro = 1; registro <= TAMANO_GRUPO; registro++) {
                    System.out.print("[" + (totalProcesado + 1) + "/" + totalEsperado + "] Huesped " + huesped + " | Registro " + registro + " (1-30): ");
                    nochesReservadas = sc.nextFloat();
                    while (nochesReservadas < VALOR_MINIMO || nochesReservadas > VALOR_MAXIMO) {
                        registrosRechazados++;
                        System.out.print("Invalido (1-30). Reintente: ");
                        nochesReservadas = sc.nextFloat();
                    }
                    registrosValidos++;
                    totalProcesado++;
                    sumaParcial += nochesReservadas;
                    sumaGeneral += nochesReservadas;
                    if (nochesReservadas > mayorValor) mayorValor = nochesReservadas;
                    if (nochesReservadas < menorValor) menorValor = nochesReservadas;

                    if (nochesReservadas < 3.0f) categoria = 1;
                    else if (nochesReservadas < 8.0f) categoria = 2;
                    else if (nochesReservadas < 15.0f) categoria = 3;
                    else categoria = 4;

                    switch (categoria) {
                        case 1:
                            if (nochesReservadas == 1.0f) System.out.println("-> Estancia de una noche");
                            else System.out.println("-> Estancia corta");
                            break;
                        case 2: System.out.println("-> Estancia media"); break;
                        case 3: System.out.println("-> Estancia prolongada"); break;
                        case 4:
                            if (nochesReservadas >= 20.0f) System.out.println("-> Larga estadia");
                            else System.out.println("-> Estancia extendida");
                            break;
                    }
                }
            }
            System.out.println("Parcial grupo: " + sumaParcial);
            System.out.print("Repetir (1=Si, 0=No): ");
            repetirProceso = sc.nextInt();
        } while (repetirProceso == 1);

        promedioGeneral = (registrosValidos > 0) ? (sumaGeneral / registrosValidos) : 0.0f;
        if (promedioGeneral >= 8.0f) clasificacionFinal = "Ocupacion de Larga Estancia";
        else if (promedioGeneral >= 3.0f) clasificacionFinal = "Ocupacion Media";
        else clasificacionFinal = "Ocupacion Corta";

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