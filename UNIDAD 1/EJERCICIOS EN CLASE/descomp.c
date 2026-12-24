#include <stdio.h>

int main(void) {
    int num, c, d, u;

    printf("Ingresa un numero entero de 3 digitos (100 a 999): ");
    scanf("%d", &num);

    // Validación del rango del número ingresado
    if (num >= 100 && num < 1000) {
        c = num / 100;          // Centenas
        d = (num / 10) % 10;    // Decenas
        u = num % 10;           // Unidades

        printf("Centenas: %d | Decenas: %d | Unidades: %d\n", c, d, u);
        printf("Suma de los digitos: %d\n", num);
    } 
    else {
        printf("Error: El numero debe ser mayor a 99 y menor a 1000.\n");
    }

    return 0;
}