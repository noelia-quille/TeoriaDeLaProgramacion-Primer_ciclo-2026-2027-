import java.util.Scanner;

public class Derivada {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int opcion;
            String entrada;
            do {
                System.out.println("\nEscriba la funcion que quiere derivar: (ej. 5, 3x2, 3x1/2, 4x2+2x, 2x2*3x3, 4x3/2x):");
                entrada = scanner.nextLine();
                String funcion = "";
                for (int i = 0; i < entrada.length(); i++) {   //quita los espacios, si los hubiera
                    if (entrada.charAt(i) != ' ') {
                        funcion = funcion + entrada.charAt(i);
                    }
                }

                System.out.println("Elija la regla de derivación que va a usar:");
                System.out.println("[1]Constante,  [2]Potencia,  [3]Suma,  [4]Resta,  [5]Producto,  [6]Cociente,  [7]Cadena, [8]Salir");
                opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> System.out.println("Derivada: 0");
                case 2 -> {
                    float coeficiente = 1, exponente = 1, signo = 1, indice = 0;
                    int i = 0;
                    if (funcion.length() > 0 && funcion.charAt(0) == '-') {
                        signo = -1;
                        i = 1;
                    }
                    while (i < funcion.length() && funcion.charAt(i) >= '0' && funcion.charAt(i) <= '9') {
                        indice = indice * 10 + (funcion.charAt(i++) - '0');
                    }
                    if (indice > 0) {
                        coeficiente = indice * signo;
                    } else if (signo == -1) {
                        coeficiente = -1;
                    }
                    while (i < funcion.length() && funcion.charAt(i) != 'x' && funcion.charAt(i) != 'X') {
                        i++;
                    }
                    if (i < funcion.length()) {
                        i++;
                        float signoExp = 1, numerador = 0;
                        if (i < funcion.length() && funcion.charAt(i) == '-') {
                            signoExp = -1;
                            i++;
                        }
                        while (i < funcion.length() && funcion.charAt(i) >= '0' && funcion.charAt(i) <= '9') {
                            numerador = numerador * 10 + (funcion.charAt(i++) - '0');
                        }
                        if (numerador > 0) {
                            exponente = numerador * signoExp;
                        }
                        if (i < funcion.length() && funcion.charAt(i) == '/') {
                            i++;
                            float denominador = 0;
                            while (i < funcion.length() && funcion.charAt(i) >= '0' && funcion.charAt(i) <= '9') {
                                denominador = denominador * 10 + (funcion.charAt(i++) - '0');
                            }
                            if (denominador != 0) {
                                exponente = (numerador / denominador) * signoExp;
                            }
                        }
                    }
                    System.out.println("Derivada: " + (coeficiente * exponente) + "*x^" + (exponente - 1));
                }
                case 3, 4, 5, 6 -> {
                    char operacion = (opcion == 3) ? '+' : (opcion == 4) ? '-' : (opcion == 5) ? '*' : '/';
                    String u = "", v = "";
                    int paso = 0;
                    for (int i = 0; i < funcion.length(); i++) {
                        if (funcion.charAt(i) == operacion && paso == 0 && (operacion != '-' || i > 0)) {
                            paso = 1;
                        } else if (paso == 0) {
                            u = u + funcion.charAt(i);
                        } else {
                            v = v + funcion.charAt(i);
                        }
                    }
                    if (opcion == 3) System.out.println("Derivada: (" + u + ")' + (" + v + ")'");
                    if (opcion == 4) System.out.println("Derivada: (" + u + ")' - (" + v + ")'");
                    if (opcion == 5) System.out.println("Derivada: (" + u + ")'*(" + v + ") + (" + u + ")*(" + v + ")'");
                    if (opcion == 6) System.out.println("Derivada: ((" + u + ")'*(" + v + ") - (" + u + ")*(" + v + ")') / (" + v + ")^2");
                }
                case 7 -> {
                    float a = 1, n = 1, indice = 0;
                    int i = (funcion.length() > 0 && funcion.charAt(0) == '(') ? 1 : 0;
                    while (i < funcion.length() && funcion.charAt(i) >= '0' && funcion.charAt(i) <= '9') {
                        indice = indice * 10 + (funcion.charAt(i++) - '0');
                    }
                    if (indice > 0) a = indice;
                    while (i < funcion.length() && funcion.charAt(i) != ')') i++;
                    if (i + 1 < funcion.length()) {
                        i++;
                        while (i < funcion.length() && funcion.charAt(i) >= '0' && funcion.charAt(i) <= '9') {
                            indice = indice * 10 + (funcion.charAt(i++) - '0');
                        }
                        if (indice > 0) n = indice;
                    }
                    System.out.println("Derivada: " + (n * a) + " * " + funcion + "^(" + (n - 1) + ")");
                }
                case 8 -> System.out.println("Fin del programa.");
                default -> System.out.println("Opcion no valida.");
            }
        } while (opcion != 8);
        scanner.close();
    }
}
}