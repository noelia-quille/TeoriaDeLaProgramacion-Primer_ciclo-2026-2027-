import java.util.Scanner;

public class Ejercicio738 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int TAMANO_GRUPO = 5;
        int PORCENTAJE = 100;
        float VALOR_MINIMO = 0.0f;
        float VALOR_MAXIMO = 1000.0f;
        float LIMITE_BAJO = 100.0f;
        float LIMITE_MEDIO = 300.0f;
        float LIMITE_ALTO = 700.0f;
        float VALOR_ESPECIAL = 0.0f;

        int cantidadProductos, repetirProceso;
        int totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0;
        int categoria1 = 0, categoria2 = 0, categoria3 = 0, categoria4 = 0;
        int especialesGrupo, especialesGeneral = 0, superanAnteriorGrupo, superanAnteriorGeneral = 0;
        float stockUnidades, sumaParcial, sumaGrupo, sumaGrupoAnterior, sumaGeneral = 0.0f;
        float mayorGrupo, menorGrupo, mayorGrupoAnterior;
        float mayorValor = VALOR_MINIMO, menorValor = VALOR_MAXIMO;
        float promedioGrupo, promedioGeneral;
        float porcentajeCategoria1 = 0.0f, porcentajeCategoria2 = 0.0f, porcentajeCategoria3 = 0.0f, porcentajeCategoria4 = 0.0f;
        String clasificacionFinal;

        System.out.print("Cantidad de productos: ");
        cantidadProductos = sc.nextInt();
        while (cantidadProductos <= 0) {
            System.out.print("Ingrese un numero mayor a 0: ");
            cantidadProductos = sc.nextInt();
        }

        do {
            sumaParcial = 0.0f;
            sumaGrupoAnterior = 0.0f;
            mayorGrupoAnterior = 0.0f;
            for (int producto = 1; producto <= cantidadProductos; producto++) {
                sumaGrupo = 0.0f;
                mayorGrupo = VALOR_MINIMO;
                menorGrupo = VALOR_MAXIMO;
                especialesGrupo = 0;
                superanAnteriorGrupo = 0;
                for (int registro = 1; registro <= TAMANO_GRUPO; registro++) {
                    System.out.print("Producto " + producto + " | Registro " + registro + " - Stock en unidades (0-1000): ");
                    stockUnidades = sc.nextFloat();
                    while (stockUnidades < VALOR_MINIMO || stockUnidades > VALOR_MAXIMO) {
                        registrosRechazados++;
                        System.out.print("Invalido (0-1000). Reintente: ");
                        stockUnidades = sc.nextFloat();
                    }
                    registrosValidos++;
                    totalProcesado++;
                    sumaGrupo += stockUnidades;
                    sumaParcial += stockUnidades;
                    sumaGeneral += stockUnidades;
                    if (stockUnidades > mayorGrupo) {
                        mayorGrupo = stockUnidades;
                    }
                    if (stockUnidades < menorGrupo) {
                        menorGrupo = stockUnidades;
                    }
                    if (stockUnidades > mayorValor) {
                        mayorValor = stockUnidades;
                    }
                    if (stockUnidades < menorValor) {
                        menorValor = stockUnidades;
                    }

                    if (stockUnidades < LIMITE_BAJO) {
                        categoria1++;
                        if (stockUnidades <= VALOR_ESPECIAL) {
                            especialesGrupo++;
                            System.out.println("-> Producto agotado");
                        } else {
                            System.out.println("-> Stock critico");
                        }
                    } else if (stockUnidades < LIMITE_MEDIO) {
                        categoria2++;
                        System.out.println("-> Stock bajo");
                    } else if (stockUnidades < LIMITE_ALTO) {
                        categoria3++;
                        System.out.println("-> Stock normal");
                    } else {
                        categoria4++;
                        System.out.println("-> Stock abundante");
                    }
                    if (producto > 1) {
                        if (stockUnidades > mayorGrupoAnterior) {
                            superanAnteriorGrupo++;
                        }
                    }
                }

                promedioGrupo = sumaGrupo / TAMANO_GRUPO;
                System.out.println("\n--- INFORME PARCIAL DEL PRODUCTO " + producto + " ---");
                System.out.println("Suma: " + sumaGrupo + " | Promedio: " + promedioGrupo + " | Mayor: " + mayorGrupo + " | Menor: " + menorGrupo);
                System.out.println("Productos agotados: " + especialesGrupo);
                if (producto == 1) {
                    System.out.println("Primer producto, sin grupo anterior");
                } else {
                    System.out.println("Superan el mayor del grupo anterior: " + superanAnteriorGrupo);
                    if (sumaGrupo > sumaGrupoAnterior) {
                        System.out.println("Suma MAYOR que el grupo anterior");
                    } else if (sumaGrupo < sumaGrupoAnterior) {
                        System.out.println("Suma MENOR que el grupo anterior");
                    } else {
                        System.out.println("Suma IGUAL al grupo anterior");
                    }
                }
                sumaGrupoAnterior = sumaGrupo;
                mayorGrupoAnterior = mayorGrupo;
                especialesGeneral += especialesGrupo;
                superanAnteriorGeneral += superanAnteriorGrupo;
            }
            System.out.println("\nParcial grupo: " + sumaParcial);
            System.out.print("Repetir (1=Si, 0=No): ");
            repetirProceso = sc.nextInt();
            while (repetirProceso != 0 && repetirProceso != 1) {
                System.out.print("Opcion invalida. Repetir (1=Si, 0=No): ");
                repetirProceso = sc.nextInt();
            }
        } while (repetirProceso == 1);

        promedioGeneral = 0.0f;
        if (registrosValidos > 0) {
            promedioGeneral = sumaGeneral / registrosValidos;
            porcentajeCategoria1 = (float) categoria1 * PORCENTAJE / registrosValidos;
            porcentajeCategoria2 = (float) categoria2 * PORCENTAJE / registrosValidos;
            porcentajeCategoria3 = (float) categoria3 * PORCENTAJE / registrosValidos;
            porcentajeCategoria4 = (float) categoria4 * PORCENTAJE / registrosValidos;
        }
        if (promedioGeneral >= LIMITE_ALTO) {
            clasificacionFinal = "Inventario Abundante";
        } else if (promedioGeneral >= LIMITE_MEDIO) {
            clasificacionFinal = "Inventario Normal";
        } else if (promedioGeneral >= LIMITE_BAJO) {
            clasificacionFinal = "Inventario Bajo";
        } else {
            clasificacionFinal = "Inventario Critico";
        }

        System.out.println("\n===== INFORME GENERAL =====");
        System.out.println("Total: " + totalProcesado);
        System.out.println("Validos: " + registrosValidos);
        System.out.println("Rechazados: " + registrosRechazados);
        System.out.printf("Promedio: %.2f%n", promedioGeneral);
        System.out.println("Mayor: " + mayorValor);
        System.out.println("Menor: " + menorValor);
        System.out.printf("CRITICO: %d (%.2f%%) | BAJO: %d (%.2f%%)%n", categoria1, porcentajeCategoria1, categoria2, porcentajeCategoria2);
        System.out.printf("NORMAL: %d (%.2f%%) | ABUNDANTE: %d (%.2f%%)%n", categoria3, porcentajeCategoria3, categoria4, porcentajeCategoria4);
        System.out.println("Productos agotados: " + especialesGeneral);
        System.out.println("Registros que superaron al grupo anterior: " + superanAnteriorGeneral);
        System.out.println("Final: " + clasificacionFinal);
        sc.close();
    }
} 
