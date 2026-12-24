import java.util.Scanner;

public class Ejercicio288 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int TAMANO_GRUPO = 5;
        float VALOR_MINIMO = 0.0f;
        float VALOR_MAXIMO = 1000.0f;

        int cantidadProductos, repetirProceso, totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0, categoria, totalEsperado;
        float stock, sumaParcial, sumaGeneral = 0.0f, mayorValor = -1.0f, menorValor = 1001.0f, promedioGeneral;
        String clasificacionFinal;

        System.out.print("Cantidad de productos: ");
        cantidadProductos = sc.nextInt();
        while (cantidadProductos <= 0) {
            System.out.print("Ingrese un numero mayor a 0: ");
            cantidadProductos = sc.nextInt();
        }
        totalEsperado = cantidadProductos * TAMANO_GRUPO;
        System.out.println("Se pediran " + totalEsperado + " registros de stock en total (" + cantidadProductos + " productos " + TAMANO_GRUPO + " registros).");

        do {
            sumaParcial = 0.0f;
            for (int producto = 1; producto <= cantidadProductos; producto++) {
                for (int registro = 1; registro <= TAMANO_GRUPO; registro++) {
                    System.out.print("[" + (totalProcesado + 1) + "/" + totalEsperado + "] Producto " + producto + " | Registro " + registro + " (0-1000): ");
                    stock = sc.nextFloat();
                    while (stock < VALOR_MINIMO || stock > VALOR_MAXIMO) {
                        registrosRechazados++;
                        System.out.print("Invalido (0-1000). Reintente: ");
                        stock = sc.nextFloat();
                    }
                    registrosValidos++;
                    totalProcesado++;
                    sumaParcial += stock;
                    sumaGeneral += stock;
                    if (stock > mayorValor) mayorValor = stock;
                    if (stock < menorValor) menorValor = stock;

                    if (stock < 100.0f) categoria = 1;
                    else if (stock < 500.0f) categoria = 2;
                    else if (stock < 800.0f) categoria = 3;
                    else categoria = 4;

                    switch (categoria) {
                        case 1:
                            if (stock == 0.0f) System.out.println("-> Agotado");
                            else System.out.println("-> Stock critico");
                            break;
                        case 2: System.out.println("-> Stock moderado"); break;
                        case 3: System.out.println("-> Stock saludable"); break;
                        case 4:
                            if (stock >= 900.0f) System.out.println("-> Sobrestock");
                            else System.out.println("-> Stock alto");
                            break;
                    }
                }
            }
            System.out.println("Parcial grupo: " + sumaParcial);
            System.out.print("Repetir (1=Si, 0=No): ");
            repetirProceso = sc.nextInt();
        } while (repetirProceso == 1);

        promedioGeneral = (registrosValidos > 0) ? (sumaGeneral / registrosValidos) : 0.0f;
        if (promedioGeneral >= 500.0f) clasificacionFinal = "Inventario Abastecido";
        else if (promedioGeneral >= 100.0f) clasificacionFinal = "Inventario Regular";
        else clasificacionFinal = "Inventario Critico";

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