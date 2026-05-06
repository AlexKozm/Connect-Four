# Connect Four — Compose HTML

Web implementation of the classic Connect Four game built with Compose HTML.

## Features

### Implemented

- Configurable board size (e.g., 10×10, 15×15)
- Configurable win condition (Connect 4 to Connect 10)
- Standard gravity: pieces stack from the bottom
- Two-player local gameplay with alternating turns
- Win / draw detection
- Responsive layout for desktop and mobile

### Partially Implemented
- Animations: CSS transition for pieces "falling" into place. 
  Known issue: pieces animate over the grid instead of within cells — visual polish pending.

### Not Implemented (Planned)
- Persistence: Intended to save game state to localStorage for recovery after refresh — started but not debugged.
- Unit Tests: Core logic is testable; tests not included due to time constraints.

## Run

- `./gradlew jsBrowserDevelopmentRun` - run application in a browser
- `./gradlew jsBrowserProductionWebpack` - produce the output in `build/dist`
