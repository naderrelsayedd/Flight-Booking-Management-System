# Flight Booking Management System

A Java Swing desktop application for managing flight bookings. Customers can browse flights, make bookings, and review their bookings; agents and administrators can manage the flight list.

> **Learning/demo project:** payments are simulated, and the current file-based storage keeps passwords and passenger details in plain text. Do not use real credentials, passport details, or payment information. This application is not suitable for production use.

## Features

- Customer registration and login
- Flight listing
- Flight booking with passenger details and simulated payment
- Customer booking history
- Agent/administrator flight creation and removal
- Local persistence using text files under `data/`
- Swing interface with optional logo support

## Requirements

- Java Development Kit (JDK) 8 or later
- Windows for the supplied batch scripts

## Build and run

Open a terminal in the project directory and run:

```powershell
.\compile.bat
.\run.bat
```

Alternatively, compile and launch manually from PowerShell:

```powershell
New-Item -ItemType Directory -Force bin | Out-Null
javac -d bin -sourcepath src src\Main.java src\models\*.java src\system\*.java src\files\*.java src\gui\*.java
java -cp bin Main
```

On first launch, the application creates local sample users and flights when the corresponding data files are absent or empty, then writes its data under `data/`. The data directory is intentionally excluded from version control because it can contain passwords and passenger passport numbers. Do not share it.

## Project layout

```text
src/
  Main.java                 Application entry point
  files/FileManager.java    Text-file persistence
  gui/                      Swing windows and shared theme
  models/                   User, flight, booking, passenger, payment models
  system/BookingSystem.java Booking and application logic
data/                       Local runtime data; not committed
resources/                  Optional logo instructions
test_app/                   Separate, unconnected Flutter counter starter
```

The UML diagram is available in [`Makarem Flight booking System.drawio.png`](Makarem%20Flight%20booking%20System.drawio.png).

## Optional logo

Place a PNG named `makarem_logo.png` in `resources/`. If it is not present, the interface displays a text fallback.

## Flutter starter

`test_app/` is a separate, unconnected Flutter starter project containing the default counter demo. It is not part of the Java booking application.

## Security and project status

This project is suitable for learning and demonstration only. It has no production authentication or payment integration, and its local text-file storage is not secure. A production system would need secure credential handling, protected data storage, validated authorization, and a real payment provider.

No license has been specified for this project.
