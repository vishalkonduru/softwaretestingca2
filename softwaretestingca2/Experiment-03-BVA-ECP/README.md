# Experiment 3: Boundary Value Analysis (BVA) and Equivalence Class Partitioning (ECP)

## Aim
Test a triangle-side input whose valid range is 1 through 20.

## Program
- `bva_ecp.c` checks whether the entered integer is in the inclusive range 1–20.
- The same validation is used to demonstrate BVA and ECP.

## Compile and run in VS Code PowerShell
Open this experiment folder in VS Code, then run:

```powershell
gcc .\bva_ecp.c -o .\bva_ecp.exe
.\bva_ecp.exe
```

If GCC is not installed, install a Windows GCC toolchain such as MSYS2 UCRT64 and add its `ucrt64\bin` directory to PATH. Reopen PowerShell and check `gcc --version`.

## Boundary Value Analysis test cases

| ID | Input | Expected output | Description |
|---|---:|---|---|
| TC1 | 0 | Invalid input | Just below minimum |
| TC2 | 1 | Valid input | Minimum |
| TC3 | 2 | Valid input | Just above minimum |
| TC4 | 19 | Valid input | Just below maximum |
| TC5 | 20 | Valid input | Maximum |
| TC6 | 21 | Invalid input | Just above maximum |

## Equivalence Class Partitioning

| Class | Representative input | Expected output |
|---|---:|---|
| Valid (1–20) | 10 | Valid input |
| Invalid (below 1) | 0 | Invalid input |
| Invalid (above 20) | 25 | Invalid input |

## Result
The program validates the allowed range and supports BVA and ECP test cases.
