# Math Adventures — Frontend Demo

A standalone browser demo inspired by the screens in the existing JavaFX application.

## Included screens
- Student login (demo-only; accepts any non-empty student ID and classroom code)
- Activity selection
- Number Recognition with Easy, Medium, and Hard levels
- Number Estimation with an interactive 0–100 number line

## Run the demo
From the repository root:

```bash
make frontend
```

Then open http://localhost:8000 in your browser.

If you do not have `make`, run this from the repository root:

```bash
python -m http.server 8000 --directory frontend-demo
```

## Important
This is a frontend demonstration. It currently uses browser-side sample game logic and does not send login details or scores to the Spring Boot backend or database.
