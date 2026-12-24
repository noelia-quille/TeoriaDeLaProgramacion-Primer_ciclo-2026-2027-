import java.util.Scanner;

public class Consumo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int CONS_CON = 1000;
        int FOCO = 15;
        int TV = 100;
        int COMPU = 300;
        int REFRI = 500;
        int MICRO = 1200;
        int LAVA = 1500;
        float consumo = 0.0f;
        float horas = 0.0f;
        int electrodomestico = 0;
        float consumo_total = 0.0f;
        int ejecutar = 0;

        System.out.println("¿Desea ejecutar el programa? ([1] = Si, [0] = No): ");
        ejecutar = sc.nextInt();

        while (ejecutar == 1) {
            System.out.println("Ingrese el electrodomestico ([1] = Foco, [2] = TV, [3] = Computadora, [4] = Refrigerador, [5] = Microondas, [6] = Lavadora): ");
            electrodomestico = sc.nextInt();
            System.out.println("Ingrese las horas de uso: ");
            horas = sc.nextFloat();

            switch (electrodomestico) {
                case 1:
                    electrodomestico = FOCO;
                    consumo = (electrodomestico * horas) / CONS_CON;
                    break;
                case 2:
                    electrodomestico = TV;
                    consumo = (electrodomestico * horas) / CONS_CON;
                    break;
                case 3:
                    electrodomestico = COMPU;
                    consumo = (electrodomestico * horas) / CONS_CON;
                    break;
                case 4:
                    electrodomestico = REFRI;
                    consumo = (electrodomestico * horas) / CONS_CON;
                    break;
                case 5:
                    electrodomestico = MICRO;
                    consumo = (electrodomestico * horas) / CONS_CON;
                    break;
                case 6:
                    electrodomestico = LAVA;
                    consumo = (electrodomestico * horas) / CONS_CON;
                    break;
                default:
                    System.out.println("Electrodomestico invalido.");
                    continue;
            }

            consumo_total += consumo;

            System.out.println("¿Desea ingresar otro electrodomestico? ([1] = Si, [0] = No): ");
            ejecutar = sc.nextInt();
        }
        System.out.println("El consumo total es: " + consumo_total + " kWh");
        sc.close();
    }
}
