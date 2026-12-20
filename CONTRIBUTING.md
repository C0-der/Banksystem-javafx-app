# Contributing

Thank you for considering a contribution.

## Before you start

- For substantial changes, open an issue first to discuss the proposed approach.
- Keep changes focused and preserve existing account and transaction behavior
  unless the issue explicitly requests a behavior change.
- Never commit `.env`, database passwords, customer data, or other secrets.

## Development setup

1. Install JDK 25 and MySQL.
2. Follow the database and `.env` setup in the [README](README.md).
3. Run the application with `mvnw.cmd javafx:run` on Windows, or `./mvnw
   javafx:run` on macOS/Linux.

## Tests and checks

Run the available test suite before submitting:

```cmd
mvnw.cmd test
```

For UI changes, include screenshots where practical and verify that existing
FXML controller IDs and event handlers still work.

## Pull requests

Please include:

- A concise description of the change and its motivation.
- The tests or checks you ran, including any that could not be run.
- Screenshots for visible UI changes.
- Any relevant issue references.
