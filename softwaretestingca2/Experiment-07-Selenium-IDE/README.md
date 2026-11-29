# Experiment 7: Selenium IDE Login Automation

## Aim
Record and run a login test using Selenium IDE without manually writing Java code.

## Test data
URL: https://practicetestautomation.com/practice-test-login/
Username: `student`
Password: `Password123`
Expected heading: `Logged In Successfully`

## Steps
1. Install the Selenium IDE extension in Chrome or Firefox.
2. Open Selenium IDE and choose **Open an existing project**.
3. Select `LoginTest.side`.
4. Open the LoginTest test case and click **Run current test case**.

## Recorded commands

| Command | Target | Value |
|---|---|---|
| open | /practice-test-login/ | |
| type | id=username | student |
| type | id=password | Password123 |
| click | css=button[type='submit'] | |
| assertText | css=h1 | Logged In Successfully |

## Expected result
The assertion passes when the success heading appears.
