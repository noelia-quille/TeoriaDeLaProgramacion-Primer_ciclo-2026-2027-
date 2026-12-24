#include <stdio.h>

void main() {
    int longitud, y = 0;
    int extremo_movido, variable = 0;
    int seleccion = 0;

    printf("Ingrese el numero de poleas: \n");
    scanf("%d", &seleccion);
    printf("Ingrese la longitud de la cuerda: \n");
    scanf("%d", &longitud);

    if (seleccion == 1) {
        extremo_movido = longitud / 2;
        variable = extremo_movido * 2;
        printf("El extremo movido es: %d\n", extremo_movido);
        printf("La longitud de la cuerda que se mueve es: %d\n", variable);
    } else if (seleccion == 2) {
        extremo_movido = longitud / 4;
        variable = extremo_movido * 4;
        printf("El extremo movido es: %d\n", extremo_movido);
        printf("La longitud de la cuerda que se mueve es: %d\n", variable);
    } else if (seleccion == 3) {
        extremo_movido = longitud / 6;
        variable = extremo_movido * 6;
        printf("El extremo movido es: %d\n", extremo_movido);
        printf("La longitud de la cuerda que se mueve es: %d\n", variable);
    } else if (seleccion == 4) {
        extremo_movido = longitud / 8;
        variable = extremo_movido * 8;
        printf("El extremo movido es: %d\n", extremo_movido);
        printf("La longitud de la cuerda que se mueve es: %d\n", variable);
    } else if (seleccion == 5) {
        extremo_movido = longitud / 10;
        variable = extremo_movido * 10;
        printf("El extremo movido es: %d\n", extremo_movido);
        printf("La longitud de la cuerda que se mueve es: %d\n", variable);
    } else {
        printf("Opcion no valida.\n");
    }
}