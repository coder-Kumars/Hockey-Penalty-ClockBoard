# 🏒 Hockey Penalty Clock Board

A minimal, single-file Java Swing application that simulates a hockey penalty clock scoreboard.

---

## Features

| Feature | Details |
|---|---|
| **Dual Penalty Timers** | Independent countdown clocks for Home and Away teams |
| **Duration Selection** | Choose **2 Min** or **5 Min** penalty per team |
| **Start / Pause** | Toggle the countdown with a single button |
| **Reset** | Instantly reset a team's timer back to 2:00 |
| **Expired Alert** | Timer label turns red when the penalty time runs out |

---

## Requirements

- **Java 8+** (JDK)

---

## How to Run

### 1. Compile
```bash
javac HockeyPenaltyClockBoard.java
```

### 2. Run
```bash
java HockeyPenaltyClockBoard
```

---

## Usage

1. Select a penalty duration (**2 Min** or **5 Min**) for the Home or Away team.
2. Press **▶ Start** to begin the countdown.
3. Press **⏸ Pause** to pause mid-penalty.
4. Press **⟳ Reset** to clear the timer back to 2:00.
5. When time expires, the display turns **red** automatically.

---

## Project Structure

```
Hockey_Penalty_Clock_Board/
├── HockeyPenaltyClockBoard.java   ← Single-file application
└── README.md                      ← This file
```

---

## Screenshot

> The board shows two penalty panels side by side — Home (blue) on the left, Away (red) on the right — each with a large countdown display and control buttons.

---

## License

Free to use and modify. No dependencies beyond the Java standard library.
