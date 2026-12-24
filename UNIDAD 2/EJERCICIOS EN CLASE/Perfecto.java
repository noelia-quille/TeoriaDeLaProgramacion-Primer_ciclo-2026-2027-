import java.util.Scanner;

public class Perfecto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número: ");
        int n = sc.nextInt();
        int sumaDivisores = 1;

        if (n <= 1){
        System.out.println("No es un número perfecto.");
        } 

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
            sumaDivisores += i;
                if (i * i != n) {
                sumaDivisores += (n / i);
                }
            }
        }
        sc.close();
        if (sumaDivisores == n) {
            System.out.println("Es un número perfecto.");
        } else {
            System.out.println("No es un número perfecto.");
        }
    } 
}
