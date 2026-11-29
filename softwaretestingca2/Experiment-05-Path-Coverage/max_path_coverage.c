#include <stdio.h>
int main(void) {
    int a, b, max;
    printf("Enter two numbers: ");
    if (scanf("%d %d", &a, &b) != 2) return 1;
    if (a > b) max = a;
    else max = b;
    printf("Maximum is: %d\n", max);
    return 0;
}
