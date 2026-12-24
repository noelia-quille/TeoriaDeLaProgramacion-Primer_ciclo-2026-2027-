#include <stdio.h>

void main() {

    int n, profundidad = 0;
    int GRAVEDAD = 9.81;
    int DENSIDAD = 1000;

    printf("Ingrese la profundidad vertical en metros: \n");
    scanf("%d", &n);

    profundidad = n * GRAVEDAD * DENSIDAD;
    printf("La presion hidrostatica es: %d Pa\n", profundidad);
}