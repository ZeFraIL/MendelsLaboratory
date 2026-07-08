# 📱 Android Application Documentation: Mendel's Laboratory

________________________________________
## 🧾 General Information
**Project Name:** 
Mendel's Laboratory

**Author(s):** 
Zeev Fraiman

**Date:** 
July 8, 2026

**Language:** 
Java

**Development Environment:** 
Android Studio

**Android Version (minSdk / targetSdk):** 
28 / 36
________________________________________
## 🎯 Project Goal
*   **Problem Solved:** Simplifies the visualization of genetic inheritance based on Mendel's laws.
*   **Importance:** Provides an interactive way to learn Punnett squares and phenotypic/genotypic ratios.
*   **Target Audience:** Biology students, teachers, and science enthusiasts.
________________________________________
## 📌 Application Requirements
### Functional Requirements
*   Select genetic traits (e.g., Seed color, Seed shape).
*   Select genotypes for two parents (AA, Aa, aa).
*   Calculate and display the Punnett square.
*   Calculate phenotypic percentages (Yellow vs Green).
*   Simulate offspring generation.

### Non-Functional Requirements
*   **Performance:** Instant calculation on the main thread.
*   **Usability:** Intuitive interface with radio groups and clear labels.
*   **Reliability:** Accurate genetic probability calculations.
________________________________________
## 🧠 General Architecture
*   **Selected Approach:**
    *   MVC (Model-View-Controller) / Monolithic Activity.

*   **Reasoning:**
    The application's scope is small and focused on a single screen with straightforward logic, making a complex architecture like MVVM unnecessary for this version.

*   **Main System Components:**
    *   `MainActivity`: Handles UI logic and input.
    *   Logic Methods: `performCrossing`, `getGametes`, `combineGametes`.
    *   UI Components: `RadioGroup`, `AlertDialog`.
________________________________________
## 🧩 UML Diagram
`[MainActivity] –> [Punnett Logic] –> [AlertDialog]`

*Explanation:*
The Activity captures user input, processes it through internal helper methods (the "Logic"), and presents the results via a custom Punnett Square dialog.
________________________________________
## 🧩 Detailed Class Description
### 📌 Class: MainActivity
**Role:**
The primary controller and entry point of the application.

**Responsibility:**
Managing the lifecycle, UI interactions, and performing genetic calculations.

**Main Methods:**
*   `onCreate()` — Initializes views and click listeners.
*   `performCrossing()` — Orchestrates the calculation of genotypes and phenotypes.
*   `showPunnettTable()` — Displays the Punnett square in a custom dialog.
*   `getGametes()` — Splits genotypes into individual alleles.

**Interaction with other classes:**
Uses `AlertDialog` for result visualization and `Random` for offspring simulation.
________________________________________
## 🔄 Application Workflow
1. User selects a trait (Color/Shape).
2. User chooses genotypes for Parent 1 and Parent 2.
3. User clicks "Cross".
4. The system calculates the Punnett square.
5. The system displays phenotypic statistics and offspring simulation.
6. A dialog shows the interactive Punnett table.
________________________________________
## 🎨 UI/UX Analysis
*   **Design Choice:** Clean layout with clear grouping of controls.
*   **Principles Used:**
    *   **Simplicity:** Minimal steps to get the result.
    *   **Logic:** Top-to-bottom flow (Trait -> Parents -> Result).
    *   **Accessibility:** Use of colors (Yellow/Green) and text labels.
*   **Improvements:** Add more traits, save history of crosses.
________________________________________
## ⚙️ Threading
*   **Used:** UI Thread (Main Thread).
*   **Reasoning:** The mathematical operations for a 2x2 Punnett square are extremely fast and do not block the UI.
*   **Prevention:**
    *   **ANR:** Tasks are too small to cause freezing.
    *   **Memory Leaks:** Proper use of context in Dialogs.
________________________________________
## 💾 Data Management
*   **Storage:** Volatile (In-memory).
*   **Reasoning:** Data is transient; no need for persistence in this simulation.
*   **Ensuring:** Correctness is validated by the genetic logic rules.
________________________________________
## 🌐 Networking
*   **Status:** None. The app works fully offline.
________________________________________
## 🔐 Security
*   **Sensitive Data:** None.
*   **Protection:** Standard Android sandbox.
________________________________________
## 🧪 Testing
*   **Unit Tests:** Can be implemented to verify `combineGametes` and `getGametes` logic.
*   **UI Tests:** Automated testing of radio button selections.
________________________________________
## 🐞 Error Handling
*   **Scenarios:** Unselected radio buttons (prevented by default selection).
*   **Reaction:** The app uses default values or ignores invalid input states.
________________________________________
## ⚡ Performance
*   **Optimizations:** Efficient String building with `StringBuilder`.
*   **Bottlenecks:** None for this scale.
________________________________________
## 🚀 Expansion Possibilities
*   Dihybrid and trihybrid crosses.
*   Support for linked genes and mutations.
*   History of experiments using a Database (Room).
