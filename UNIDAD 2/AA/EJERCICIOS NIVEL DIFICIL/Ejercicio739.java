import java.util.Scanner;

public class Ejercicio739 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int TAMANO_GRUPO = 5;
        int PORCENTAJE = 100;
        float VALOR_MINIMO = 0.0f;
        float VALOR_MAXIMO = 10000.0f;
        float LIMITE_BAJO = 1000.0f;
        float LIMITE_MEDIO = 5000.0f;
        float LIMITE_ALTO = 8000.0f;
        float VALOR_ESPECIAL = 9000.0f;

        int cantidadClientes, repetirProceso;
        int totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0;
        int categoria1 = 0, categoria2 = 0, categoria3 = 0, categoria4 = 0;
        int especialesGrupo, especialesGeneral = 0, superanAnteriorGrupo, superanAnteriorGeneral = 0;
        float saldoCuenta, sumaParcial, sumaGrupo, sumaGrupoAnterior, sumaGeneral = 0.0f;
        float mayorGrupo, menorGrupo, mayorGrupoAnterior;
        float mayorValor = VALOR_MINIMO, menorValor = VALOR_MAXIMO;
        float promedioGrupo, promedioGeneral;
        float porcentajeCategoria1 = 0.0f, porcentajeCategoria2 = 0.0f, porcentajeCategoria3 = 0.0f, porcentajeCategoria4 = 0.0f;
        String clasificacionFinal;

        System.out.print("Cantidad de clientes: ");
        cantidadClientes = teclado.nextInt();
        while (cantidadClientes <= 0) {
            System.out.print("Ingrese un numero mayor a 0: ");
            cantidadClientes = teclado.nextInt();
        }

        do {
            sumaParcial = 0.0f;
            sumaGrupoAnterior = 0.0f;
            mayorGrupoAnterior = 0.0f;
            for (int cliente = 1; cliente <= cantidadClientes; cliente++) {
                sumaGrupo = 0.0f;
                mayorGrupo = VALOR_MINIMO;
                menorGrupo = VALOR_MAXIMO;
                especialesGrupo = 0;
                superanAnteriorGrupo = 0;
                for (int registro = 1; registro <= TAMANO_GRUPO; registro++) {
                    System.out.print("Cliente " + cliente + " | Registro " + registro + " - Saldo USD (0-10000): ");
                    saldoCuenta = teclado.nextFloat();
                    while (saldoCuenta < VALOR_MINIMO || saldoCuenta > VALOR_MAXIMO) {
                        registrosRechazados++;
                        System.out.print("Invalido (0-10000). Reintente: ");
                        saldoCuenta = teclado.nextFloat();
                    }
                    registrosValidos++;
                    totalProcesado++;
                    sumaGrupo += saldoCuenta;
                    sumaParcial += saldoCuenta;
                    sumaGeneral += saldoCuenta;
                    if (saldoCuenta > mayorGrupo) {
                        mayorGrupo = saldoCuenta;
                    }
                    if (saldoCuenta < menorGrupo) {
                        menorGrupo = saldoCuenta;
                    }
                    if (saldoCuenta > mayorValor) {
                        mayorValor = saldoCuenta;
                    }
                    if (saldoCuenta < menorValor) {
                        menorValor = saldoCuenta;
                    }

                    if (saldoCuenta < LIMITE_BAJO) {
                        categoria1++;
                        System.out.println("-> Cuenta basica");
                    } else if (saldoCuenta < LIMITE_MEDIO) {
                        categoria2++;
                        System.out.println("-> Cuenta estandar");
                    } else if (saldoCuenta < LIMITE_ALTO) {
                        categoria3++;
                        System.out.println("-> Cuenta preferencial");
                    } else {
                        categoria4++;
                        if (saldoCuenta >= VALOR_ESPECIAL) {
                            especialesGrupo++;
                            System.out.println("-> Cuenta de alta vigilancia");
                        } else {
                            System.out.println("-> Cuenta premium");
                        }
                    }
                    if (cliente > 1) {
                        if (saldoCuenta > mayorGrupoAnterior) {
                            superanAnteriorGrupo++;
                        }
                    }
                }

                promedioGrupo = sumaGrupo / TAMANO_GRUPO;
                System.out.println("\n--- INFORME PARCIAL DEL CLIENTE " + cliente + " ---");
                System.out.println("Suma: " + sumaGrupo + " | Promedio: " + promedioGrupo + " | Mayor: " + mayorGrupo + " | Menor: " + menorGrupo);
                System.out.println("Cuentas de alta vigilancia (>= " + VALOR_ESPECIAL + "): " + especialesGrupo);
                if (cliente == 1) {
                    System.out.println("Primer cliente, sin grupo anterior");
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
            repetirProceso = teclado.nextInt();
            while (repetirProceso != 0 && repetirProceso != 1) {
                System.out.print("Opcion invalida. Repetir (1=Si, 0=No): ");
                repetirProceso = teclado.nextInt();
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
            clasificacionFinal = "Cartera Premium";
        } else if (promedioGeneral >= LIMITE_MEDIO) {
            clasificacionFinal = "Cartera Preferencial";
        } else if (promedioGeneral >= LIMITE_BAJO) {
            clasificacionFinal = "Cartera Estandar";
        } else {
            clasificacionFinal = "Cartera Basica";
        }

        System.out.println("\n===== INFORME GENERAL =====");
        System.out.println("Total: " + totalProcesado);
        System.out.println("Validos: " + registrosValidos);
        System.out.println("Rechazados: " + registrosRechazados);
        System.out.printf("Promedio: %.2f%n", promedioGeneral);
        System.out.println("Mayor: " + mayorValor);
        System.out.println("Menor: " + menorValor);
        System.out.printf("BASICA: %d (%.2f%%) | ESTANDAR: %d (%.2f%%)%n", categoria1, porcentajeCategoria1, categoria2, porcentajeCategoria2);
        System.out.printf("PREFERENCIAL: %d (%.2f%%) | PREMIUM: %d (%.2f%%)%n", categoria3, porcentajeCategoria3, categoria4, porcentajeCategoria4);
        System.out.println("Cuentas de alta vigilancia: " + especialesGeneral);
        System.out.println("Registros que superaron al grupo anterior: " + superanAnteriorGeneral);
        System.out.println("Final: " + clasificacionFinal);
        teclado.close();
    }
}