import java.util.Scanner;

public class Ejercicio746 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int TAMANO_GRUPO = 5;
        int PORCENTAJE = 100;
        float VALOR_MINIMO = 1.0f;
        float VALOR_MAXIMO = 30.0f;
        float LIMITE_BAJO = 3.0f;
        float LIMITE_MEDIO = 7.0f;
        float LIMITE_ALTO = 15.0f;
        float VALOR_ESPECIAL = 28.0f;

        int cantidadHuespedes, repetirProceso;
        int totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0;
        int categoria1 = 0, categoria2 = 0, categoria3 = 0, categoria4 = 0;
        int especialesGrupo, especialesGeneral = 0, superanAnteriorGrupo, superanAnteriorGeneral = 0;
        float nochesReservadas, sumaParcial, sumaGrupo, sumaGrupoAnterior, sumaGeneral = 0.0f;
        float mayorGrupo, menorGrupo, mayorGrupoAnterior;
        float mayorValor = VALOR_MINIMO, menorValor = VALOR_MAXIMO;
        float promedioGrupo, promedioGeneral;
        float porcentajeCategoria1 = 0.0f, porcentajeCategoria2 = 0.0f, porcentajeCategoria3 = 0.0f, porcentajeCategoria4 = 0.0f;
        String clasificacionFinal;

        System.out.print("Cantidad de huespedes: ");
        cantidadHuespedes = sc.nextInt();
        while (cantidadHuespedes <= 0) {
            System.out.print("Ingrese un numero mayor a 0: ");
            cantidadHuespedes = sc.nextInt();
        }

        do {
            sumaParcial = 0.0f;
            sumaGrupoAnterior = 0.0f;
            mayorGrupoAnterior = 0.0f;
            for (int huesped = 1; huesped <= cantidadHuespedes; huesped++) {
                sumaGrupo = 0.0f;
                mayorGrupo = VALOR_MINIMO;
                menorGrupo = VALOR_MAXIMO;
                especialesGrupo = 0;
                superanAnteriorGrupo = 0;
                for (int registro = 1; registro <= TAMANO_GRUPO; registro++) {
                    System.out.print("Huesped " + huesped + " | Registro " + registro + " - Noches reservadas (1-30): ");
                    nochesReservadas = sc.nextFloat();
                    while (nochesReservadas < VALOR_MINIMO || nochesReservadas > VALOR_MAXIMO) {
                        registrosRechazados++;
                        System.out.print("Invalido (1-30). Reintente: ");
                        nochesReservadas = sc.nextFloat();
                    }
                    registrosValidos++;
                    totalProcesado++;
                    sumaGrupo += nochesReservadas;
                    sumaParcial += nochesReservadas;
                    sumaGeneral += nochesReservadas;
                    if (nochesReservadas > mayorGrupo) {
                        mayorGrupo = nochesReservadas;
                    }
                    if (nochesReservadas < menorGrupo) {
                        menorGrupo = nochesReservadas;
                    }
                    if (nochesReservadas > mayorValor) {
                        mayorValor = nochesReservadas;
                    }
                    if (nochesReservadas < menorValor) {
                        menorValor = nochesReservadas;
                    }

                    if (nochesReservadas < LIMITE_BAJO) {
                        categoria1++;
                        System.out.println("-> Estancia corta");
                    } else if (nochesReservadas < LIMITE_MEDIO) {
                        categoria2++;
                        System.out.println("-> Estancia media");
                    } else if (nochesReservadas < LIMITE_ALTO) {
                        categoria3++;
                        System.out.println("-> Estancia larga");
                    } else {
                        categoria4++;
                        if (nochesReservadas >= VALOR_ESPECIAL) {
                            especialesGrupo++;
                            System.out.println("-> Estancia extendida");
                        } else {
                            System.out.println("-> Estancia prolongada");
                        }
                    }
                    if (huesped > 1) {
                        if (nochesReservadas > mayorGrupoAnterior) {
                            superanAnteriorGrupo++;
                        }
                    }
                }

                promedioGrupo = sumaGrupo / TAMANO_GRUPO;
                System.out.println("\n--- INFORME PARCIAL DEL HUESPED " + huesped + " ---");
                System.out.println("Suma: " + sumaGrupo + " | Promedio: " + promedioGrupo + " | Mayor: " + mayorGrupo + " | Menor: " + menorGrupo);
                System.out.println("Estancias extendidas (>= " + VALOR_ESPECIAL + "): " + especialesGrupo);
                if (huesped == 1) {
                    System.out.println("Primer huesped, sin grupo anterior");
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
            clasificacionFinal = "Ocupacion Prolongada";
        } else if (promedioGeneral >= LIMITE_MEDIO) {
            clasificacionFinal = "Ocupacion de Larga Estancia";
        } else if (promedioGeneral >= LIMITE_BAJO) {
            clasificacionFinal = "Ocupacion Media";
        } else {
            clasificacionFinal = "Ocupacion Corta";
        }

        System.out.println("\n===== INFORME GENERAL =====");
        System.out.println("Total: " + totalProcesado);
        System.out.println("Validos: " + registrosValidos);
        System.out.println("Rechazados: " + registrosRechazados);
        System.out.printf("Promedio: %.2f%n", promedioGeneral);
        System.out.println("Mayor: " + mayorValor);
        System.out.println("Menor: " + menorValor);
        System.out.printf("CORTA: %d (%.2f%%) | MEDIA: %d (%.2f%%)%n", categoria1, porcentajeCategoria1, categoria2, porcentajeCategoria2);
        System.out.printf("LARGA: %d (%.2f%%) | PROLONGADA: %d (%.2f%%)%n", categoria3, porcentajeCategoria3, categoria4, porcentajeCategoria4);
        System.out.println("Estancias extendidas: " + especialesGeneral);
        System.out.println("Registros que superaron al grupo anterior: " + superanAnteriorGeneral);
        System.out.println("Final: " + clasificacionFinal);
        sc.close();
    }
}