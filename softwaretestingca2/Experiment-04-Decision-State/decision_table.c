#include <stdio.h>
#include <string.h>

int main(void) {
    char username[20], password[20];

    printf("Enter username: ");
    if (fgets(username, sizeof(username), stdin) == NULL)
        return 1;
    username[strcspn(username, "\n")] = '\0';

    printf("Enter password: ");
    if (fgets(password, sizeof(password), stdin) == NULL)
        return 1;
    password[strcspn(password, "\n")] = '\0';

    if (strcmp(username, "") == 0 && strcmp(password, "") == 0)
        printf("Error: Missing Credentials\n");
    else if (strcmp(username, "admin") != 0)
        printf("Error: Invalid Username\n");
    else if (strcmp(password, "admin123") != 0)
        printf("Error: Invalid Password\n");
    else
        printf("Login successful\n");

    return 0;
}
