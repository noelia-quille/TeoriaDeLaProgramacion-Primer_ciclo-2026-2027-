import java.util.Scanner;

public class PromedioEdadW {
    public static void main(String[] args) {
        try (Scanner sn = new Scanner(System.in)) {
            int option = 0;
            int contador = 0;
            int edad = 0;
            float promedio;

            while (option == 1) {
                System.out.println("Ingrese la edad: ");
                edad = edad + sn.nextInt();
                contador++;
                System.out.println("Presione 1 si quiere agregar otra edad, de lo contrario presione 0: ");
                option = sn.nextInt();
            }

            promedio = (float)edad / (float)contador;
            System.out.println("El promedio de edad es ---> " + promedio);
        }
    }
}
