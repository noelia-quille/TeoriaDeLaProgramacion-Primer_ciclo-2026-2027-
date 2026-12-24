import java.util.Scanner;
public class Hola {
    public static void main(String[] args) {
        float a, b, c;
        int option;
        int lop=0;
//MENU
try (Scanner sc = new Scanner(System.in)) {
    System.out.println("Bienvenido a la calculadora\n Menu");

    while(lop==0){

    System.out.println("Opcion 1: Suma");
    System.out.println("Opcion 2: Resta");
    System.out.println("Opcion 3: Multiplicacion");
    System.out.println("Opcion 4: Division");
    option = sc.nextInt();
    //Datos
    System.out.println("Ingrese a:");
        a = sc.nextFloat();
        System.out.println("Ingrese b:");
        b = sc.nextFloat();System.out.println("Ingrese a:");
        
        switch (option) {
            case 1 -> {
                c = a + b;
                System.out.println("La suma de " + a + " y " + b + " es: " + c);
            }
            case 2 -> {
                c = a - b;
                System.out.println("La resta de " + a + " y " + b + " es: " + c);
            }
            case 3 -> {
                c = a * b;
                System.out.println("La multiplicacion de " + a + " y " + b + " es: " + c);
            }
            case 4 -> {
                if (b != 0) {
                    c = a / b;
                    System.out.println("La division de " + a + " y " + b + " es: " + c);
                } else {
                    System.out.println("Error: Division por cero no permitida");
                }
            }
            default -> System.out.println("Elige bien la opcion");
        }

            System.out.println("ingrese 0 para continuar o otro numero para salir");
            lop = sc.nextInt();
    }
    sc.close();    
    }
    }
}