import java.util.Scanner;

public class Coordenada {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int opcion = 0;
            String entrada;
            String dirNS;
            String dirEO;
            float x;
            float y;
            double r;
            double anguloPolar;
            double anguloRumbo;

            while (opcion != 3) {
                System.out.println("Elija la opción: [1] Coordenadas polares  [2] Coordenadas geograficas  [3] Salir");
                opcion = sc.nextInt();
                sc.nextLine();

                if (opcion == 1 || opcion == 2) {
                    System.out.print("Ingrese coordenadas (x; y): ");
                    entrada = sc.nextLine();

                    String limpia = entrada.replace("(", "").replace(")", "").trim();
                    String[] partes = limpia.split(";");

                    if (partes.length == 2) {
                        x = Float.parseFloat(partes[0].trim());
                        y = Float.parseFloat(partes[1].trim());
                        r = Math.hypot(x, y);

                        if (opcion == 1) {
                            anguloPolar = Math.toDegrees(Math.atan2(y, x));
                            System.out.printf("Polares --> Módulo: %.2f y Ángulo: %.2f grados%n", r, anguloPolar);
                        } else {
                            if (y >= 0) {
                                dirNS = "N";
                            } else {
                                dirNS = "S";
                            }

                            if (x >= 0) {
                                dirEO = "E";
                            } else {
                                dirEO = "O";
                            }

                            anguloRumbo = Math.toDegrees(Math.atan2(Math.abs(x), Math.abs(y)));
                            System.out.printf("Geograficas --> Módulo: %.2f, %s %.2f grados %s%n", r, dirNS, anguloRumbo, dirEO);
                        }
                    } else {
                        System.out.println("Entrada invalida. Use el formato (x; y)");
                    }
                } else if (opcion != 3) {
                    System.out.println("Opcion invalida.");
                }
            }

            System.out.println("Programa finalizado.");
        }
    }
}
 