# NYC City Guide Application
 
A Java Swing desktop application for exploring New York City, points of interest, public transit routes, and local events, built with an OOP-based partial MVC architecture and no external dependencies.
 
## Overview
 
This application provides an interactive GUI for navigating NYC's key locations and events. It was designed to demonstrate how large, heterogeneous datasets (attractions, transit, events) can be organized and queried through a structured desktop interface without a backend server or database.
 
## Features
 
- Browse and search NYC points of interest by category
- View public transit routes relevant to selected locations
- Submit and display user reviews for attractions
- Filter local events by date and category
- Interactive Java Swing GUI with custom component layout
## Architecture
 
| Layer | Implementation |
|---|---|
| UI | Java Swing - custom panels, tables, input forms |
| Structure | Partial MVC - separated data, display, and interaction logic |
| Data management | `ArrayList` collections with custom typed model classes |
| Design | OOP - custom classes for `Location`, `Event`, `Review`, `Transit` |
 
## How to run
 
**Requirements:** Java 11+
 
```bash
# Compile
javac -d bin src/**/*.java
 
# Run
java -cp bin Main
```
 
Or open in Eclipse / IntelliJ and run `Main.java` directly.
 
## Repository structure
 
```
nyc-city-guide/
├── src/
│   ├── Main.java
│   ├── model/         # Location, Event, Review, Transit classes
│   ├── view/          # Swing panels and GUI components
│   └── controller/    # Event handlers and navigation logic
└── README.md
```
 
## Technical highlights
 
- Custom `ArrayList`-backed data model with typed entity classes (no ORM or external database)
- Event filtering via predicate-style methods on collection iterators
- Review submission system with in-memory state management across GUI sessions
- Transit route display with multi-stop path rendering in Swing
## Context
 
Developed March-May 2025 at NYU Tandon. Demonstrates production-minded OOP design, GUI component architecture, and data management without external framework dependencies.
