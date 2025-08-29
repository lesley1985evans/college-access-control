# College Room Access Control System

Small Java app that controls room access by **role**, **room type**, and **room state** (Normal/Emergency).  
Implements **Strategy** (role rules), **Factory** (user creation), and a façade-style **AccessControlSystem**.

---

## Features
- Add / manage **Users** (role + card ID) and **Rooms** (type + state)
- Toggle **Room State**: NORMAL ⇄ EMERGENCY
- **Simulate Swipe** → returns Granted/Refused and **writes a daily log**
- View **today’s log** inside the UI

---

## Tech / Requirements
- Java **17+**
- Built with **NetBeans** (Swing UI). No DB; text-file logging.

---

## Project Structure
src/
controller/AccessControlSystem.java
factory/UserFactory.java
model/ (User, SwipeCard, Room, enums, role classes)
strategy/ (AccessStrategy + role strategies)
view/ (MainUI, optional Main)
uml/ # use case, class, sequence, activity diagrams
screenshots/ # UI & log screenshots
docs/ # user guide, demo script, release notes

## Build & Run

### — NetBeans
1. Open the project in **NetBeans**.
2. Set **Run → Main Class** to `view.MainUI` (or right-click `MainUI.java` → **Run File**).
3. Click **Run Project** (green ▶).
