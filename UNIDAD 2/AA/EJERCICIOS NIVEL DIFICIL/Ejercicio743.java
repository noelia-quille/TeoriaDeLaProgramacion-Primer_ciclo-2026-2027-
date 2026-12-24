import java.util.Scanner;

public class Ejercicio743 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int TAMANO_GRUPO = 5;
        int PORCENTAJE = 100;
        float VALOR_MINIMO = 1.0f;
        float VALOR_MAXIMO = 1000.0f;
        float LIMITE_BAJO = 100.0f;
        float LIMITE_MEDIO = 300.0f;
        float LIMITE_ALTO = 600.0f;
        float VALOR_ESPECIAL = 900.0f;

        int cantidadMedidores, repetirProceso;
        int totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0;
        int categoria1 = 0, categoria2 = 0, categoria3 = 0, categoria4 = 0;
        int especialesGrupo, especialesGeneral = 0, superanAnteriorGrupo, superanAnteriorGeneral = 0;
        float consumoKilovatios, sumaParcial, sumaGrupo, sumaGrupoAnterior, sumaGeneral = 0.0f;
        float mayorGrupo, menorGrupo, mayorGrupoAnterior;
        float mayorValor = VALOR_MINIMO, menorValor = VALOR_MAXIMO;
        float promedioGrupo, promedioGeneral;
        float porcentajeCategoria1 = 0.0f, porcentajeCategoria2 = 0.0f, porcentajeCategoria3 = 0.0f, porcentajeCategoria4 = 0.0f;
        String clasificacionFinal;

        System.out.print("Cantidad de medidores: ");
        cantidadMedidores = sc.nextInt();
        while (cantidadMedidores <= 0) {
            System.out.print("Ingrese un numero mayor a 0: ");
            cantidadMedidores = sc.nextInt();
        }

        do {
            sumaParcial = 0.0f;
            sumaGrupoAnterior = 0.0f;
            mayorGrupoAnterior = 0.0f;
            for (int medidor = 1; medidor <= cantidadMedidores; medidor++) {
                sumaGrupo = 0.0f;
                mayorGrupo = VALOR_MINIMO;
                menorGrupo = VALOR_MAXIMO;
                especialesGrupo = 0;
                superanAnteriorGrupo = 0;
                for (int registro = 1; registro <= TAMANO_GRUPO; registro++) {
                    System.out.print("Medidor " + medidor + " | Registro " + registro + " - Consumo en kWh (1-1000): ");
                    consumoKilovatios = sc.nextFloat();
                    while (consumoKilovatios < VALOR_MINIMO || consumoKilovatios > VALOR_MAXIMO) {
                        registrosRechazados++;
                        System.out.print("Invalido (1-1000). Reintente: ");
                        consumoKilovatios = sc.nextFloat();
                    }
                    registrosValidos++;
                    totalProcesado++;
                    sumaGrupo += consumoKilovatios;
                    sumaParcial += consumoKilovatios;
                    sumaGeneral += consumoKilovatios;
                    if (consumoKilovatios > mayorGrupo) {
                        mayorGrupo = consumoKilovatios;
                    }
                    if (consumoKilovatios < menorGrupo) {
                        menorGrupo = consumoKilovatios;
                    }
                    if (consumoKilovatios > mayorValor) {
                        mayorValor = consumoKilovatios;
                    }
                    if (consumoKilovatios < menorValor) {
                        menorValor = consumoKilovatios;
                    }

                    if (consumoKilovatios < LIMITE_BAJO) {
                        categoria1++;
                        System.out.println("-> Consumo bajo");
                    } else if (consumoKilovatios < LIMITE_MEDIO) {
                        categoria2++;
                        System.out.println("-> Consumo moderado");
                    } else if (consumoKilovatios < LIMITE_ALTO) {
                        categoria3++;
                        System.out.println("-> Consumo alto");
                    } else {
                        categoria4++;
                        if (consumoKilovatios >= VALOR_ESPECIAL) {
                            especialesGrupo++;
                            System.out.println("-> Consumo critico");
                        } else {
                            System.out.println("-> Consumo muy alto");
                        }
                    }
                    if (medidor > 1) {
                        if (consumoKilovatios > mayorGrupoAnterior) {
                            superanAnteriorGrupo++;
                        }
                    }
                }

                promedioGrupo = sumaGrupo / TAMANO_GRUPO;
                System.out.println("\n--- INFORME PARCIAL DEL MEDIDOR " + medidor + " ---");
                System.out.println("Suma: " + sumaGrupo + " | Promedio: " + promedioGrupo + " | Mayor: " + mayorGrupo + " | Menor: " + menorGrupo);
                System.out.println("Consumos criticos (>= " + VALOR_ESPECIAL + "): " + especialesGrupo);
                if (medidor == 1) {
                    System.out.println("Primer medidor, sin grupo anterior");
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
            clasificacionFinal = "Consumo Muy Alto";
        } else if (promedioGeneral >= LIMITE_MEDIO) {
            clasificacionFinal = "Consumo Alto";
        } else if (promedioGeneral >= LIMITE_BAJO) {
            clasificacionFinal = "Consumo Moderado";
        } else {
            clasificacionFinal = "Consumo Bajo";
        }

        System.out.println("\n===== INFORME GENERAL =====");
        System.out.println("Total: " + totalProcesado);
        System.out.println("Validos: " + registrosValidos);
        System.out.println("Rechazados: " + registrosRechazados);
        System.out.printf("Promedio: %.2f%n", promedioGeneral);
        System.out.println("Mayor: " + mayorValor);
        System.out.println("Menor: " + menorValor);
        System.out.printf("BAJO: %d (%.2f%%) | MODERADO: %d (%.2f%%)%n", categoria1, porcentajeCategoria1, categoria2, porcentajeCategoria2);
        System.out.printf("ALTO: %d (%.2f%%) | MUY ALTO: %d (%.2f%%)%n", categoria3, porcentajeCategoria3, categoria4, porcentajeCategoria4);
        System.out.println("Consumos criticos: " + especialesGeneral);
        System.out.println("Registros que superaron al grupo anterior: " + superanAnteriorGeneral);
        System.out.println("Final: " + clasificacionFinal);
        sc.close();
    }
}