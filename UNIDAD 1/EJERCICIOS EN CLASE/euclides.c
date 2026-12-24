#include <stdio.h>

int main(void) {
    int a, b, q, r, mcd;

    printf("Ingresa el primer numero: ");
    scanf("%d", &a);
    
    printf("Ingresa el segundo numero: ");
    scanf("%d", &b);

// --- NIVEL 1 ---
    if (b == 0) {
        mcd = a;
    } 
    else {
        q = a / b;
        r = a - (b * q); // Fórmula: r = a - (b * q)
        a = b;
        b = r;

        if (b == 0) {
        mcd = a;
        } 
        else {
            q = a / b;
            r = a - (b * q);
            a = b;
            b = r;

            if (b == 0) {
                mcd = a;
            } 
            else {
                q = a / b;
                r = a - (b * q);
                a = b;
                b = r;

                if (b == 0) {
                    mcd = a;
                } 
                else {
                    q = a / b;
                    r = a - (b * q);
                    a = b;
                    b = r;

                    if (b == 0) {
                        mcd = a;
                    } 
                    else {
                        q = a / b;
                        r = a - (b * q);
                        mcd = r; 
                    }
                }
            }
        }
    }

    printf("El MCD es: %d\n", mcd);

    return 0;
}