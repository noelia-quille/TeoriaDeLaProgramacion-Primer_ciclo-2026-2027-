import java.util.Scanner;

public class Ejercicio737 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int TAMANO_GRUPO = 5;
        int PORCENTAJE = 100;
        float VALOR_MINIMO = 100.0f;
        float VALOR_MAXIMO = 5000.0f;
        float LIMITE_BAJO = 1000.0f;
        float LIMITE_MEDIO = 2500.0f;
        float LIMITE_ALTO = 4000.0f;
        float VALOR_ESPECIAL = 4800.0f;

        int cantidadVendedores, repetirProceso;
        int totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0;
        int categoria1 = 0, categoria2 = 0, categoria3 = 0, categoria4 = 0;
        int especialesGrupo, especialesGeneral = 0, superanAnteriorGrupo, superanAnteriorGeneral = 0;
        float totalVendido, sumaParcial, sumaGrupo, sumaGrupoAnterior, sumaGeneral = 0.0f;
        float mayorGrupo, menorGrupo, mayorGrupoAnterior;
        float mayorValor = VALOR_MINIMO, menorValor = VALOR_MAXIMO;
        float promedioGrupo, promedioGeneral;
        float porcentajeCategoria1 = 0.0f, porcentajeCategoria2 = 0.0f, porcentajeCategoria3 = 0.0f, porcentajeCategoria4 = 0.0f;
        String clasificacionFinal;

        System.out.print("Cantidad de vendedores: ");
        cantidadVendedores = sc.nextInt();
        while (cantidadVendedores <= 0) {
            System.out.print("Ingrese un numero mayor a 0: ");
            cantidadVendedores = sc.nextInt();
        }

        do {
            sumaParcial = 0.0f;
            sumaGrupoAnterior = 0.0f;
            mayorGrupoAnterior = 0.0f;
            for (int vendedor = 1; vendedor <= cantidadVendedores; vendedor++) {
                sumaGrupo = 0.0f;
                mayorGrupo = VALOR_MINIMO;
                menorGrupo = VALOR_MAXIMO;
                especialesGrupo = 0;
                superanAnteriorGrupo = 0;
                for (int registro = 1; registro <= TAMANO_GRUPO; registro++) {
                    System.out.print("Vendedor " + vendedor + " | Registro " + registro + " - Total vendido USD (100-5000): ");
                    totalVendido = sc.nextFloat();
                    while (totalVendido < VALOR_MINIMO || totalVendido > VALOR_MAXIMO) {
                        registrosRechazados++;
                        System.out.print("Invalido (100-5000). Reintente: ");
                        totalVendido = sc.nextFloat();
                    }
                    registrosValidos++;
                    totalProcesado++;
                    sumaGrupo += totalVendido;
                    sumaParcial += totalVendido;
                    sumaGeneral += totalVendido;
                    if (totalVendido > mayorGrupo) {
                        mayorGrupo = totalVendido;
                    }
                    if (totalVendido < menorGrupo) {
                        menorGrupo = totalVendido;
                    }
                    if (totalVendido > mayorValor) {
                        mayorValor = totalVendido;
                    }
                    if (totalVendido < menorValor) {
                        menorValor = totalVendido;
                    }

                    if (totalVendido < LIMITE_BAJO) {
                        categoria1++;
                        System.out.println("-> Venta baja");
                    } else if (totalVendido < LIMITE_MEDIO) {
                        categoria2++;
                        System.out.println("-> Venta media");
                    } else if (totalVendido < LIMITE_ALTO) {
                        categoria3++;
                        System.out.println("-> Venta alta");
                    } else {
                        categoria4++;
                        if (totalVendido >= VALOR_ESPECIAL) {
                            especialesGrupo++;
                            System.out.println("-> Venta sobresaliente");
                        } else {
                            System.out.println("-> Venta excelente");
                        }
                    }
                    if (vendedor > 1) {
                        if (totalVendido > mayorGrupoAnterior) {
                            superanAnteriorGrupo++;
                        }
                    }
                }

                promedioGrupo = sumaGrupo / TAMANO_GRUPO;
                System.out.println("\n--- INFORME PARCIAL DEL VENDEDOR " + vendedor + " ---");
                System.out.println("Suma: " + sumaGrupo + " | Promedio: " + promedioGrupo + " | Mayor: " + mayorGrupo + " | Menor: " + menorGrupo);
                System.out.println("Ventas sobresalientes (>= " + VALOR_ESPECIAL + "): " + especialesGrupo);
                if (vendedor == 1) {
                    System.out.println("Primer vendedor, sin grupo anterior");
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
            clasificacionFinal = "Rendimiento Excelente";
        } else if (promedioGeneral >= LIMITE_MEDIO) {
            clasificacionFinal = "Rendimiento Alto";
        } else if (promedioGeneral >= LIMITE_BAJO) {
            clasificacionFinal = "Rendimiento Medio";
        } else {
            clasificacionFinal = "Rendimiento Bajo";
        }

        System.out.println("\nINFORME GENERAL:");
        System.out.println("Total: " + totalProcesado);
        System.out.println("Validos: " + registrosValidos);
        System.out.println("Rechazados: " + registrosRechazados);
        System.out.printf("Promedio: %.2f%n", promedioGeneral);
        System.out.println("Mayor: " + mayorValor);
        System.out.println("Menor: " + menorValor);
        System.out.printf("BAJO: %d (%.2f%%) | MEDIO: %d (%.2f%%)%n", categoria1, porcentajeCategoria1, categoria2, porcentajeCategoria2);
        System.out.printf("ALTO: %d (%.2f%%) | EXCELENTE: %d (%.2f%%)%n", categoria3, porcentajeCategoria3, categoria4, porcentajeCategoria4);
        System.out.println("Ventas sobresalientes: " + especialesGeneral);
        System.out.println("Registros que superaron al grupo anterior: " + superanAnteriorGeneral);
        System.out.println("Final: " + clasificacionFinal);
        sc.close();
    }
}