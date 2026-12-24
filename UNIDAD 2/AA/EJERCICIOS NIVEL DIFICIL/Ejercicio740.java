import java.util.Scanner;

public class Ejercicio740 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int TAMANO_GRUPO = 5;
        int PORCENTAJE = 100;
        float VALOR_MINIMO = 10.0f;
        float VALOR_MAXIMO = 2000.0f;
        float LIMITE_BAJO = 500.0f;
        float LIMITE_MEDIO = 1000.0f;
        float LIMITE_ALTO = 1500.0f;
        float VALOR_ESPECIAL = 1900.0f;

        int cantidadOperarios, repetirProceso;
        int totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0;
        int categoria1 = 0, categoria2 = 0, categoria3 = 0, categoria4 = 0;
        int especialesGrupo, especialesGeneral = 0, superanAnteriorGrupo, superanAnteriorGeneral = 0;
        float unidadesProducidas, sumaParcial, sumaGrupo, sumaGrupoAnterior, sumaGeneral = 0.0f;
        float mayorGrupo, menorGrupo, mayorGrupoAnterior;
        float mayorValor = VALOR_MINIMO, menorValor = VALOR_MAXIMO;
        float promedioGrupo, promedioGeneral;
        float porcentajeCategoria1 = 0.0f, porcentajeCategoria2 = 0.0f, porcentajeCategoria3 = 0.0f, porcentajeCategoria4 = 0.0f;
        String clasificacionFinal;

        System.out.print("Cantidad de operarios: ");
        cantidadOperarios = sc.nextInt();
        while (cantidadOperarios <= 0) {
            System.out.print("Ingrese un numero mayor a 0: ");
            cantidadOperarios = sc.nextInt();
        }

        do {
            sumaParcial = 0.0f;
            sumaGrupoAnterior = 0.0f;
            mayorGrupoAnterior = 0.0f;
            for (int operario = 1; operario <= cantidadOperarios; operario++) {
                sumaGrupo = 0.0f;
                mayorGrupo = VALOR_MINIMO;
                menorGrupo = VALOR_MAXIMO;
                especialesGrupo = 0;
                superanAnteriorGrupo = 0;
                for (int registro = 1; registro <= TAMANO_GRUPO; registro++) {
                    System.out.print("Operario " + operario + " | Registro " + registro + " - Unidades producidas (10-2000): ");
                    unidadesProducidas = sc.nextFloat();
                    while (unidadesProducidas < VALOR_MINIMO || unidadesProducidas > VALOR_MAXIMO) {
                        registrosRechazados++;
                        System.out.print("Invalido (10-2000). Reintente: ");
                        unidadesProducidas = sc.nextFloat();
                    }
                    registrosValidos++;
                    totalProcesado++;
                    sumaGrupo += unidadesProducidas;
                    sumaParcial += unidadesProducidas;
                    sumaGeneral += unidadesProducidas;
                    if (unidadesProducidas > mayorGrupo) {
                        mayorGrupo = unidadesProducidas;
                    }
                    if (unidadesProducidas < menorGrupo) {
                        menorGrupo = unidadesProducidas;
                    }
                    if (unidadesProducidas > mayorValor) {
                        mayorValor = unidadesProducidas;
                    }
                    if (unidadesProducidas < menorValor) {
                        menorValor = unidadesProducidas;
                    }

                    if (unidadesProducidas < LIMITE_BAJO) {
                        categoria1++;
                        System.out.println("-> Produccion baja");
                    } else if (unidadesProducidas < LIMITE_MEDIO) {
                        categoria2++;
                        System.out.println("-> Produccion regular");
                    } else if (unidadesProducidas < LIMITE_ALTO) {
                        categoria3++;
                        System.out.println("-> Produccion buena");
                    } else {
                        categoria4++;
                        if (unidadesProducidas >= VALOR_ESPECIAL) {
                            especialesGrupo++;
                            System.out.println("-> Produccion record");
                        } else {
                            System.out.println("-> Produccion excelente");
                        }
                    }
                    if (operario > 1) {
                        if (unidadesProducidas > mayorGrupoAnterior) {
                            superanAnteriorGrupo++;
                        }
                    }
                }

                promedioGrupo = sumaGrupo / TAMANO_GRUPO;
                System.out.println("\n--- INFORME PARCIAL DEL OPERARIO " + operario + " ---");
                System.out.println("Suma: " + sumaGrupo + " | Promedio: " + promedioGrupo + " | Mayor: " + mayorGrupo + " | Menor: " + menorGrupo);
                System.out.println("Producciones record (>= " + VALOR_ESPECIAL + "): " + especialesGrupo);
                if (operario == 1) {
                    System.out.println("Primer operario, sin grupo anterior");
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
            clasificacionFinal = "Produccion Excelente";
        } else if (promedioGeneral >= LIMITE_MEDIO) {
            clasificacionFinal = "Produccion Buena";
        } else if (promedioGeneral >= LIMITE_BAJO) {
            clasificacionFinal = "Produccion Regular";
        } else {
            clasificacionFinal = "Produccion Baja";
        }

        System.out.println("\n===== INFORME GENERAL =====");
        System.out.println("Total: " + totalProcesado);
        System.out.println("Validos: " + registrosValidos);
        System.out.println("Rechazados: " + registrosRechazados);
        System.out.printf("Promedio: %.2f%n", promedioGeneral);
        System.out.println("Mayor: " + mayorValor);
        System.out.println("Menor: " + menorValor);
        System.out.printf("BAJA: %d (%.2f%%) | REGULAR: %d (%.2f%%)%n", categoria1, porcentajeCategoria1, categoria2, porcentajeCategoria2);
        System.out.printf("BUENA: %d (%.2f%%) | EXCELENTE: %d (%.2f%%)%n", categoria3, porcentajeCategoria3, categoria4, porcentajeCategoria4);
        System.out.println("Producciones record: " + especialesGeneral);
        System.out.println("Registros que superaron al grupo anterior: " + superanAnteriorGeneral);
        System.out.println("Final: " + clasificacionFinal);
        sc.close();
    }
}