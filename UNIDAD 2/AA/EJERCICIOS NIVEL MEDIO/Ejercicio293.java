import java.util.Scanner;

public class Ejercicio293 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int TAMANO_GRUPO = 5;
        float VALOR_MINIMO = 1.0f;
        float VALOR_MAXIMO = 1000.0f;

        int cantidadMedidores, repetirProceso, totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0, categoria, totalEsperado;
        float consumo, sumaParcial, sumaGeneral = 0.0f, mayorValor = -1.0f, menorValor = 1001.0f, promedioGeneral;
        String clasificacionFinal;

        System.out.print("Cantidad de medidores: ");
        cantidadMedidores = sc.nextInt();
        while (cantidadMedidores <= 0) {
            System.out.print("Ingrese un numero mayor a 0: ");
            cantidadMedidores = sc.nextInt();
        }
        totalEsperado = cantidadMedidores * TAMANO_GRUPO;
        System.out.println("Se pediran " + totalEsperado + " consumos en total (" + cantidadMedidores + " medidores " + TAMANO_GRUPO + " registros).");

        do {
            sumaParcial = 0.0f;
            for (int medidor = 1; medidor <= cantidadMedidores; medidor++) {
                for (int registro = 1; registro <= TAMANO_GRUPO; registro++) {
                    System.out.print("[" + (totalProcesado + 1) + "/" + totalEsperado + "] Medidor " + medidor + " | Registro " + registro + " (1-1000): ");
                    consumo = sc.nextFloat();
                    while (consumo < VALOR_MINIMO || consumo > VALOR_MAXIMO) {
                        registrosRechazados++;
                        System.out.print("Invalido (1-1000). Reintente: ");
                        consumo = sc.nextFloat();
                    }
                    registrosValidos++;
                    totalProcesado++;
                    sumaParcial += consumo;
                    sumaGeneral += consumo;
                    if (consumo > mayorValor) mayorValor = consumo;
                    if (consumo < menorValor) menorValor = consumo;

                    if (consumo < 150.0f) categoria = 1;
                    else if (consumo < 400.0f) categoria = 2;
                    else if (consumo < 700.0f) categoria = 3;
                    else categoria = 4;

                    switch (categoria) {
                        case 1:
                            if (consumo <= 50.0f) System.out.println("-> Consumo muy bajo");
                            else System.out.println("-> Consumo bajo");
                            break;
                        case 2: System.out.println("-> Consumo moderado"); break;
                        case 3: System.out.println("-> Consumo elevado"); break;
                        case 4:
                            if (consumo >= 850.0f) System.out.println("-> Consumo critico");
                            else System.out.println("-> Consumo alto");
                            break;
                    }
                }
            }
            System.out.println("Parcial grupo: " + sumaParcial);
            System.out.print("Repetir (1=Si, 0=No): ");
            repetirProceso = sc.nextInt();
        } while (repetirProceso == 1);

        promedioGeneral = (registrosValidos > 0) ? (sumaGeneral / registrosValidos) : 0.0f;
        if (promedioGeneral >= 400.0f) clasificacionFinal = "Demanda Energetica Alta";
        else if (promedioGeneral >= 150.0f) clasificacionFinal = "Demanda Energetica Moderada";
        else clasificacionFinal = "Demanda Energetica Baja";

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