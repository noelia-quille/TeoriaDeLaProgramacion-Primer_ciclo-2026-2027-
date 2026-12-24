import java.util.Scanner;

public class Ejercicio741 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int TAMANO_GRUPO = 5;
        int PORCENTAJE = 100;
        float VALOR_MINIMO = 1.0f;
        float VALOR_MAXIMO = 500.0f;
        float LIMITE_BAJO = 50.0f;
        float LIMITE_MEDIO = 150.0f;
        float LIMITE_ALTO = 300.0f;
        float VALOR_ESPECIAL = 450.0f;

        int cantidadConductores, repetirProceso;
        int totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0;
        int categoria1 = 0, categoria2 = 0, categoria3 = 0, categoria4 = 0;
        int especialesGrupo, especialesGeneral = 0, superanAnteriorGrupo, superanAnteriorGeneral = 0;
        float distanciaKilometros, sumaParcial, sumaGrupo, sumaGrupoAnterior, sumaGeneral = 0.0f;
        float mayorGrupo, menorGrupo, mayorGrupoAnterior;
        float mayorValor = VALOR_MINIMO, menorValor = VALOR_MAXIMO;
        float promedioGrupo, promedioGeneral;
        float porcentajeCategoria1 = 0.0f, porcentajeCategoria2 = 0.0f, porcentajeCategoria3 = 0.0f, porcentajeCategoria4 = 0.0f;
        String clasificacionFinal;

        System.out.print("Cantidad de conductores: ");
        cantidadConductores = sc.nextInt();
        while (cantidadConductores <= 0) {
            System.out.print("Ingrese un numero mayor a 0: ");
            cantidadConductores = sc.nextInt();
        }

        do {
            sumaParcial = 0.0f;
            sumaGrupoAnterior = 0.0f;
            mayorGrupoAnterior = 0.0f;
            for (int conductor = 1; conductor <= cantidadConductores; conductor++) {
                sumaGrupo = 0.0f;
                mayorGrupo = VALOR_MINIMO;
                menorGrupo = VALOR_MAXIMO;
                especialesGrupo = 0;
                superanAnteriorGrupo = 0;
                for (int registro = 1; registro <= TAMANO_GRUPO; registro++) {
                    System.out.print("Conductor " + conductor + " | Registro " + registro + " - Distancia en km (1-500): ");
                    distanciaKilometros = sc.nextFloat();
                    while (distanciaKilometros < VALOR_MINIMO || distanciaKilometros > VALOR_MAXIMO) {
                        registrosRechazados++;
                        System.out.print("Invalido (1-500). Reintente: ");
                        distanciaKilometros = sc.nextFloat();
                    }
                    registrosValidos++;
                    totalProcesado++;
                    sumaGrupo += distanciaKilometros;
                    sumaParcial += distanciaKilometros;
                    sumaGeneral += distanciaKilometros;
                    if (distanciaKilometros > mayorGrupo) {
                        mayorGrupo = distanciaKilometros;
                    }
                    if (distanciaKilometros < menorGrupo) {
                        menorGrupo = distanciaKilometros;
                    }
                    if (distanciaKilometros > mayorValor) {
                        mayorValor = distanciaKilometros;
                    }
                    if (distanciaKilometros < menorValor) {
                        menorValor = distanciaKilometros;
                    }

                    if (distanciaKilometros < LIMITE_BAJO) {
                        categoria1++;
                        System.out.println("-> Viaje corto");
                    } else if (distanciaKilometros < LIMITE_MEDIO) {
                        categoria2++;
                        System.out.println("-> Viaje medio");
                    } else if (distanciaKilometros < LIMITE_ALTO) {
                        categoria3++;
                        System.out.println("-> Viaje largo");
                    } else {
                        categoria4++;
                        if (distanciaKilometros >= VALOR_ESPECIAL) {
                            especialesGrupo++;
                            System.out.println("-> Viaje de distancia extrema");
                        } else {
                            System.out.println("-> Viaje muy largo");
                        }
                    }
                    if (conductor > 1) {
                        if (distanciaKilometros > mayorGrupoAnterior) {
                            superanAnteriorGrupo++;
                        }
                    }
                }

                promedioGrupo = sumaGrupo / TAMANO_GRUPO;
                System.out.println("\n--- INFORME PARCIAL DEL CONDUCTOR " + conductor + " ---");
                System.out.println("Suma: " + sumaGrupo + " | Promedio: " + promedioGrupo + " | Mayor: " + mayorGrupo + " | Menor: " + menorGrupo);
                System.out.println("Viajes de distancia extrema (>= " + VALOR_ESPECIAL + "): " + especialesGrupo);
                if (conductor == 1) {
                    System.out.println("Primer conductor, sin grupo anterior");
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
            clasificacionFinal = "Operacion de Muy Larga Distancia";
        } else if (promedioGeneral >= LIMITE_MEDIO) {
            clasificacionFinal = "Operacion de Larga Distancia";
        } else if (promedioGeneral >= LIMITE_BAJO) {
            clasificacionFinal = "Operacion de Media Distancia";
        } else {
            clasificacionFinal = "Operacion de Corta Distancia";
        }

        System.out.println("\n===== INFORME GENERAL =====");
        System.out.println("Total: " + totalProcesado);
        System.out.println("Validos: " + registrosValidos);
        System.out.println("Rechazados: " + registrosRechazados);
        System.out.printf("Promedio: %.2f%n", promedioGeneral);
        System.out.println("Mayor: " + mayorValor);
        System.out.println("Menor: " + menorValor);
        System.out.printf("CORTA: %d (%.2f%%) | MEDIA: %d (%.2f%%)%n", categoria1, porcentajeCategoria1, categoria2, porcentajeCategoria2);
        System.out.printf("LARGA: %d (%.2f%%) | MUY LARGA: %d (%.2f%%)%n", categoria3, porcentajeCategoria3, categoria4, porcentajeCategoria4);
        System.out.println("Viajes de distancia extrema: " + especialesGeneral);
        System.out.println("Registros que superaron al grupo anterior: " + superanAnteriorGeneral);
        System.out.println("Final: " + clasificacionFinal);
        sc.close();
    }
}