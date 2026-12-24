import java.util.Scanner;

public class Actividad {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String palabra;
            String res;

            System.out.println("Ingrese una palabra");
            palabra = scanner.next();

            //for(int i = palabra.length(); i >= 0; i--){
            //    res = res+palabra.charAt(i);
            //}

            //System.out.println("La palabra invertida es: " +res);
            res = " ";

            for(int i = 0; i < palabra.length(); i++){
                res = res+palabra.charAt(i)+res;
            }

            System.out.println("La palabra invertida es: " +res);
            scanner.close();
        }
    }
}