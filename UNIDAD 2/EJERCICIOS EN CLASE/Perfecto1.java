import java.util.Scanner;

public class Perfecto1 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

        int sumaDivisores = 1;
        int n = 0;

        System.out.print("Introduce un número: ");
        n = sc.nextInt();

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


