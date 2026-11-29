# Experiment 4: Decision Table and State Transition Testing

## Aim
Apply decision table testing to login validation and state transition testing to an ATM PIN flow.

## Files
- `decision_table.c`: checks username and password combinations.
- `state_transition.c`: allows three PIN attempts before blocking the card.

## Compile and run in VS Code PowerShell

Decision table:
```powershell
gcc .\decision_table.c -o .\decision_table.exe
.\decision_table.exe
```

State transition:
```powershell
gcc .\state_transition.c -o .\state_transition.exe
.\state_transition.exe
```

## Decision table test cases

| ID | Username | Password | Expected output |
|---|---|---|---|
| TC1 | admin | admin123 | Login successful |
| TC2 | user | admin123 | Error: Invalid Username |
| TC3 | admin | pass | Error: Invalid Password |
| TC4 | empty | empty | Error: Missing Credentials |

The program uses `fgets()` so empty inputs can actually be entered and tested.

## State transition test cases

| ID | Current state | Input | Next state | Expected output |
|---|---|---|---|---|
| TC1 | Card inserted (S0) | Correct PIN | Allowed (S1) | Transaction Allowed |
| TC2 | S0 | First wrong PIN | S0 | Incorrect PIN. Attempt 1 of 3 |
| TC3 | S0 | Second wrong PIN | S0 | Incorrect PIN. Attempt 2 of 3 |
| TC4 | S0 | Third wrong PIN | Blocked (S2) | Card Blocked due to 3 wrong attempts |

Correct PIN for the demonstration: `1234`.

## Result
Decision table and state transition examples were implemented in C.
