#include <stdio.h>

int main(void) {
    float V, R1, R2, Req, I, P;
    int tipo_conexion;

    printf("=== ANALIZADOR DE CIRCUITO ELECTRICO ===\n");
    printf("Seleccione tipo de conexion (1: Serie, 2: Paralelo): ");
    scanf("%d", &tipo_conexion);

    // Validación del tipo de conexión ingresado
    if (tipo_conexion != 1 && tipo_conexion != 2) {
        printf("\nError: Codigo de conexion invalido. Ingrese 1 para Serie o 2 para Paralelo.\n");
    } 
    else {
        
        printf("Ingrese la tension de la fuente (V): ");
        scanf("%f", &V);

        printf("Ingrese la Resistencia 1 (Ohmios): ");
        scanf("%f", &R1);

        printf("Ingrese la Resistencia 2 (Ohmios): ");
        scanf("%f", &R2);

        // Validación de valores ingresados
        if (V <= 0 || R1 <= 0 || R2 <= 0) {
            printf("\nError: La tension y las resistencias deben ser mayores a 0.\n");
        } 
        else {
            
            if (tipo_conexion == 1) {
                Req = R1 + R2; // Conexión en Serie
            } 
            else {
                Req = (R1 * R2) / (R1 + R2); // Conexión en Paralelo 
            }

            printf("Resistencia Equivalente (Req): %.2f Ohmios\n", Req);

            // Límite mínimo de la Resistencia Equivalente (3 Ohmios)
            if (Req < 3.0) {
                printf("Error: La Resistencia Equivalente (%.2f Ohmios) es menor al minimo admisible (3 Ohmios).\n", Req);
                printf("Estado del Circuito: INSEGURO\n");
            } 
            else {
                // Si todo lo demás es correcto, se puede calcular la corriente y potencia
                I = V / Req;
                P = V * I;

                printf("Corriente (I): %.2f A\n", I);
                printf("Potencia (P): %.2f W\n", P);

                // Límites (I > 2A, P > 20W)
                if (I > 2.0 && P > 20.0) {
                    printf("\nERROR: Se excedieron AMBOS limites (Corriente > 2A y Potencia > 20W).\n");
                    printf("Estado del Circuito: INSEGURO\n");
                } 
                else if (I > 2.0) {
                    printf("\nERROR: Se excedio el limite de Corriente (Maxima permitida: 2A).\n");
                    printf("Estado del Circuito: INSEGURO\n");
                } 
                else if (P > 20.0) {
                    printf("\nERROR: Se excedio el limite de Potencia (Maxima permitida: 20W).\n");
                    printf("Estado del Circuito: INSEGURO\n");
                } 
                
                else {
                    printf("\nEstado del Circuito: SEGURO (Cumple con todos los parametros del fabricante).\n");
                }
            }
        }
    }

    return 0;
}