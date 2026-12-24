import java.util.Scanner;

public class Ejercicio289 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int TAMANO_GRUPO = 5;
        float VALOR_MINIMO = 0.0f;
        float VALOR_MAXIMO = 10000.0f;

        int cantidadClientes, repetirProceso, totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0, categoria, totalEsperado;
        float saldo, sumaParcial, sumaGeneral = 0.0f, mayorValor = -1.0f, menorValor = 10001.0f, promedioGeneral;
        String clasificacionFinal;

        System.out.print("Cantidad de clientes: ");
        cantidadClientes = sc.nextInt();
        
        while (cantidadClientes <= 0) {
            System.out.print("Ingrese un numero mayor a 0: ");
            cantidadClientes = sc.nextInt();
        }
        totalEsperado = cantidadClientes * TAMANO_GRUPO;
        System.out.println("Se pediran " + totalEsperado + " saldos en total (" + cantidadClientes + " clientes " + TAMANO_GRUPO + " registros).");

        do {
            sumaParcial = 0.0f;
            for (int cliente = 1; cliente <= cantidadClientes; cliente++) {
                for (int registro = 1; registro <= TAMANO_GRUPO; registro++) {
                    System.out.print("[" + (totalProcesado + 1) + "/" + totalEsperado + "] Cliente " + cliente + " | Registro " + registro + " (0-10000): ");
                    saldo = sc.nextFloat();
                    while (saldo < VALOR_MINIMO || saldo > VALOR_MAXIMO) {
                        registrosRechazados++;
                        System.out.print("Invalido (0-10000). Reintente: ");
                        saldo = sc.nextFloat();
                    }
                    registrosValidos++;
                    totalProcesado++;
                    sumaParcial += saldo;
                    sumaGeneral += saldo;
                    if (saldo > mayorValor) mayorValor = saldo;
                    if (saldo < menorValor) menorValor = saldo;

                    if (saldo < 500.0f) categoria = 1;
                    else if (saldo < 3000.0f) categoria = 2;
                    else if (saldo < 8000.0f) categoria = 3;
                    else categoria = 4;

                    switch (categoria) {
                        case 1:
                            if (saldo == 0.0f) System.out.println("-> Saldo en cero");
                            else System.out.println("-> Saldo basico");
                            break;
                        case 2: System.out.println("-> Saldo medio"); break;
                        case 3: System.out.println("-> Saldo elevado"); break;
                        case 4:
                            if (saldo >= 9000.0f) System.out.println("-> Saldo VIP");
                            else System.out.println("-> Saldo preferencial");
                            break;
                    }
                }
            }
            System.out.println("Parcial grupo: " + sumaParcial);
            System.out.print("Repetir (1=Si, 0=No): ");
            repetirProceso = sc.nextInt();
        } while (repetirProceso == 1);

        promedioGeneral = (registrosValidos > 0) ? (sumaGeneral / registrosValidos) : 0.0f;
        if (promedioGeneral >= 3000.0f) clasificacionFinal = "Cartera Alta";
        else if (promedioGeneral >= 500.0f) clasificacionFinal = "Cartera Media";
        else clasificacionFinal = "Cartera Basica";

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