#include <stdio.h>

int main() {
    
    int NOTA_APROBATORIA = 60;
    float PORCENTAJE_LAB = 0.3;
    float PORCENTAJE_CER = 0.7;
    float C1, C2, NL, NC, C3 = 0.0;

    printf("Ingrese la nota del primer certamen: ");
    scanf("%f", &C1);
    
    printf("Ingrese la nota del segundo certamen: ");
    scanf("%f", &C2);
    
    printf("Ingrese la nota del laboratorio: ");
    scanf("%f", &NL);

    NC = (NOTA_APROBATORIA - (NL * PORCENTAJE_LAB)) / PORCENTAJE_CER;
    C3 = (NC * 3) - C1 - C2;

    if (C3 < 0) {
        printf("El estudiante ya ha aprobado el curso, la nota mínima necesaria en el tercer certamen es: %.2f\n", C3);
    } else if (C3 > 0) {
        printf("El estudiante necesita obtener al menos %.2f en el tercer certamen para aprobar el curso.\n", C3);
    }

    return 0;
}
