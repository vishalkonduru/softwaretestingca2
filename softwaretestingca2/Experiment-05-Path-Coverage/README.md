# Experiment 5: Path Coverage and Control Flow Graph Testing

## Aim
Use control-flow decisions to identify and execute independent program paths.

## Program 1: Maximum of two numbers (C)
Run in VS Code PowerShell:
```powershell
gcc .\max_path_coverage.c -o .\max_path_coverage.exe
.\max_path_coverage.exe
```

| Path | Input (a, b) | Expected output | Branch |
|---|---|---|---|
| 1 | 10, 5 | Maximum is: 10 | a > b (true) |
| 2 | 3, 9 | Maximum is: 9 | a > b (false) |

CFG: Start → Read a,b → Decision (a>b) → max=a / max=b → Print max → End.

## Program 2: Student result (Java)
```powershell
javac .\StudentResult.java
java StudentResult
```

| Path | Marks | Attendance | Expected result |
|---|---:|---|---|
| 1 | -1 | true | Invalid |
| 2 | 30 | true | Fail |
| 3 | 55 | true | Pass |
| 4 | 55 | false | Fail (attendance) |
| 5 | 70 | true | Merit |
| 6 | 85 | true | Distinction |

Five decision points give V(G) = 5 + 1 = 6.

## Result
The true and false branches of the maximum program and six result-calculation paths are represented.
