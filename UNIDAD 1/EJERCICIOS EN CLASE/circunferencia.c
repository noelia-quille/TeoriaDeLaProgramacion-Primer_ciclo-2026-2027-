#include <stdio.h>
#include <math.h> 

int main(void) {
    float x1, y1, r1;
    float x2, y2, r2;
    float d, suma, dif_abs;

    printf("Ingrese x1, y1 y el radio r1: ");
    scanf("%f %f %f", &x1, &y1, &r1);

    printf("Ingrese x2, y2 y el radio r2: ");
    scanf("%f %f %f", &x2, &y2, &r2);

    // Validación de radios, deben ser positivos y mayores que 0
    if (r1 <= 0 || r2 <= 0) {
        printf("\nError: Los radios deben ser estrictamente mayores que 0.\n");
    } 
    else {
        d = sqrt(pow(x2 - x1, 2) + pow(y2 - y1, 2));
        
        // Variables para la suma y diferencia de radios
        suma = r1 + r2;        // Suma de radios
        dif_abs = fabs(r1 - r2); // Diferencia absoluta de los radios

        printf("Distancia entre centros (d): %.2f\n", d);
        printf("Suma de radios: %.2f\n", suma);
        printf("Diferencia absoluta de radios: %.2f\n", d > dif_abs ? dif_abs : dif_abs ); 

        // Clasificación de las circunferencias según la distancia y los radios
        if (d == 0 && r1 == r2) {
            printf("Clasificacion: Circunferencias COINCIDENTES\n");
        } 
        else if (d > suma) {
            printf("Clasificacion: Circunferencias EXTERIORES\n");
        } 
        else if (d == suma) {
            printf("Clasificacion: Circunferencias TANGENTES EXTERIORES\n");
        } 
        else if (d > dif_abs && d < suma) {
            printf("Clasificacion: Circunferencias SECANTES\n");
        } 
        else if (d == dif_abs && d > 0) {
            printf("Clasificacion: Circunferencias TANGENTES INTERIORES\n");
        } 
        else if (d < dif_abs) {
            printf("Clasificacion: Circunferencias INTERIORES\n");
        } 
        else {
            printf("Clasificacion: Circunferencias Concentricas\n");
        }
    }

    return 0;
}