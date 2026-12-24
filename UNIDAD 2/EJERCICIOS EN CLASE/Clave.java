import java.util.Scanner;

public class Clave {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            String clave = "abc123";
            int intentos = 3;
            String usuario;

            while (intentos > 0) {
                System.out.println("Adivina la contraseña \n(Pista: Tiene 3 letras minúsculas y 3 números consecutivos):");
                usuario = scanner.nextLine();

                if (!usuario.equals(clave)) {
                    intentos--;
                    System.out.println("Contraseña incorrecta");
                } else {
                    System.out.println("Contraseña correcta");
                    break;
                }

                if (intentos == 0)
                System.out.println("La contraseña correcta era: abc123");

            }
        }
    }
}