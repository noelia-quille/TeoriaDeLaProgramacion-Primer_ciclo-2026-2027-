import java.util.Scanner;

public class Ejercicio287 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int TAMANO_GRUPO = 5;
        float VALOR_MINIMO = 100.0f;
        float VALOR_MAXIMO = 5000.0f;

        int cantidadVendedores, repetirProceso, totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0, categoria, totalEsperado;
        float totalVendido, sumaParcial, sumaGeneral = 0.0f, mayorValor = -1.0f, menorValor = 5001.0f, promedioGeneral;
        String clasificacionFinal;

        System.out.print("Cantidad de vendedores: ");
        cantidadVendedores = sc.nextInt();
        while (cantidadVendedores <= 0) {
            System.out.print("Ingrese un numero mayor a 0: ");
            cantidadVendedores = sc.nextInt();
        }
        totalEsperado = cantidadVendedores * TAMANO_GRUPO;
        System.out.println("Se pediran " + totalEsperado + " ventas en total (" + cantidadVendedores + " vendedores " + TAMANO_GRUPO + " registros).");

        do {
            sumaParcial = 0.0f;
            for (int vendedor = 1; vendedor <= cantidadVendedores; vendedor++) {
                for (int registro = 1; registro <= TAMANO_GRUPO; registro++) {
                    System.out.print("[" + (totalProcesado + 1) + "/" + totalEsperado + "] Vendedor " + vendedor + " | Registro " + registro + " (100-5000): ");
                    totalVendido = sc.nextFloat();
                    while (totalVendido < VALOR_MINIMO || totalVendido > VALOR_MAXIMO) {
                        registrosRechazados++;
                        System.out.print("Invalido (100-5000). Reintente: ");
                        totalVendido = sc.nextFloat();
                    }
                    registrosValidos++;
                    totalProcesado++;
                    sumaParcial += totalVendido;
                    sumaGeneral += totalVendido;
                    if (totalVendido > mayorValor) mayorValor = totalVendido;
                    if (totalVendido < menorValor) menorValor = totalVendido;

                    if (totalVendido < 1000.0f) categoria = 1;
                    else if (totalVendido < 2500.0f) categoria = 2;
                    else if (totalVendido < 4000.0f) categoria = 3;
                    else categoria = 4;

                    switch (categoria) {
                        case 1:
                            if (totalVendido == VALOR_MINIMO) System.out.println("-> Limite minimo");
                            else System.out.println("-> Venta baja");
                            break;
                        case 2: System.out.println("-> Venta moderada"); break;
                        case 3: System.out.println("-> Venta buena"); break;
                        case 4:
                            if (totalVendido >= 4500.0f) System.out.println("-> Venta sobresaliente");
                            else System.out.println("-> Venta alta");
                            break;
                    }
                }
            }
            System.out.println("Parcial grupo: " + sumaParcial);
            System.out.print("Repetir (1=Si, 0=No): ");
            repetirProceso = sc.nextInt();
        } while (repetirProceso == 1);

        promedioGeneral = (registrosValidos > 0) ? (sumaGeneral / registrosValidos) : 0.0f;
        if (promedioGeneral >= 2500.0f) clasificacionFinal = "Desempeno Comercial Alto";
        else if (promedioGeneral >= 1000.0f) clasificacionFinal = "Desempeno Comercial Medio";
        else clasificacionFinal = "Desempeno Comercial Bajo";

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