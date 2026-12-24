#include <stdio.h>

void main() {
    int a = 0;
    int b = 0;
    int div_prop_a = 0;
    int div_prop_b = 0;

    printf("Ingrese el primer numero: ");
    scanf("%d", &a);
    printf("Ingrese el segundo numero: ");
    scanf("%d", &b);

    if (a > 50) {
        printf("El primer numero debe ser menor o igual a 50 \n");
    }

    if (b > 50) {
        printf("El segundo numero debe ser menor o igual a 50 \n");
    }

    if (a <= 50 && b <= 50) {
        div_prop_a = a % 1;
        div_prop_b = b % 1;
    }

    printf("La division del primer numero es: %d \n", div_prop_a);
    printf("La division del segundo numero es: %d \n", div_prop_b);
}