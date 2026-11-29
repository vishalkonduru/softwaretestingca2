#include <stdio.h>

int main(void) {
    int a;

    printf("Enter side of triangle (1-20): ");
    if (scanf("%d", &a) != 1) {
        printf("Invalid input\n");
        return 1;
    }

    if (a >= 1 && a <= 20)
        printf("Valid input\n");
    else
        printf("Invalid input\n");

    return 0;
}
