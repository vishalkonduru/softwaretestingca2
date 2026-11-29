# Bugzilla API Simulation

## Objective
This Python program demonstrates a simplified bug-creation and bug-tracking workflow using a simulated Bugzilla bug store.

**Note:** This is a simulation only. It does not connect to a real Bugzilla server or send an API request. The bug is stored temporarily in the Python dictionary named `bugs`.

## Requirements
- Python 3 installed
- Visual Studio Code (optional)
- PowerShell terminal

Check Python:

```powershell
python --version
```

If the `python` command is unavailable, try:

```powershell
py --version
```

## Run the program

Open PowerShell in this folder:

```powershell
cd path\to\softwaretestingca2\others
```

Run:

```powershell
python .\bugzilla_api_simulation.py
```

Or, if you use the Python launcher:

```powershell
py .\bugzilla_api_simulation.py
```

## Syntax check (optional)

Python is interpreted, so there is no separate compile step like Java or C. To check the file for syntax errors without running it:

```powershell
python -m py_compile .\bugzilla_api_simulation.py
```

A successful syntax check creates a `__pycache__` folder. It does not indicate that a real Bugzilla API was contacted.

## Expected output

```text
Bug Created: {"id": 12345}
Bug Details:
{
    "bugs": [
        {
            "id": 12345,
            "summary": "Test Bug via API",
            "status": "NEW",
            "product": "TestProduct"
        }
    ]
}
```

The exact indentation of the JSON output is controlled by `json.dumps(..., indent=4)`.

## What the program does

1. Imports Python's built-in `json` module.
2. Creates a dictionary to store simulated bugs.
3. Defines the bug information in `create_payload`.
4. Assigns the simulated bug ID `12345`.
5. Stores the bug details in the dictionary.
6. Retrieves the bug using `bugs.get(bug_id)`.
7. Prints the bug details as formatted JSON.

## Important commands

| Purpose | PowerShell command |
|---|---|
| Check Python version | `python --version` |
| Run program | `python .\bugzilla_api_simulation.py` |
| Syntax check | `python -m py_compile .\bugzilla_api_simulation.py` |
