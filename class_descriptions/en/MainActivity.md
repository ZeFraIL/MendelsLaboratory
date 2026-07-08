# Class Description: MainActivity

________________________________________
## 1. General Information
*   **Class Name:** `MainActivity`
*   **Type:** Activity
*   **Purpose:** This is the main "entry point" and the only screen of the application. It acts as the brain of the laboratory, responsible for gathering user input (genotypes of parents), performing genetic calculations based on Mendel's laws, and displaying the results.
*   **Interaction:** It interacts with the Android System to manage the screen lifecycle and uses `AlertDialog` (pop-up windows) to show detailed tables.

________________________________________
## 2. Variables (Class Fields)

| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `radioTrait` | `RadioGroup` | Stores the selection of the genetic trait (Color or Shape). | `onCreate`, `performCrossing` |
| `radioParent1` | `RadioGroup` | Stores the genotype selection for the first parent. | `onCreate`, `performCrossing` |
| `radioParent2` | `RadioGroup` | Stores the genotype selection for the second parent. | `onCreate`, `performCrossing` |
| `buttonCross` | `Button` | The button that triggers the calculation logic. | `onCreate` |
| `textResult` | `TextView` | The text area on the main screen where results are shown. | `onCreate`, `performCrossing` |

*   **Explanation:** These variables hold references to the visual elements (Views) on the screen. By "finding" them in the code, we can read what the user selected or change the text that the user sees.

________________________________________
## 3. Classroom Methods

### Method name: `onCreate`
*   **Type:** `protected`
*   **Return value:** `void` (returns nothing)
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `savedInstanceState` | `Bundle` | Stores data if the activity is recreated. |
*   **What does it do:**
    1.  Calls the parent's `onCreate` to set up standard Android stuff.
    2.  `setContentView`: Loads the visual design (XML layout) onto the screen.
    3.  `findViewById`: Connects our Java variables to the buttons and text on the screen.
    4.  `setOnClickListener`: Tells the application, "When the Cross button is clicked, run the `performCrossing` method."
*   **When called:** Automatically by the Android system when the app starts.

### Method name: `performCrossing`
*   **Type:** `private`
*   **Return value:** `void`
*   **What does it do:**
    1.  Determines which trait is selected (Color vs. Shape).
    2.  Gets the genotypes (like "AA" or "Aa") from the parents.
    3.  Calculates the Punnett square (a 2x2 grid of genetic possibilities).
    4.  Counts how many "Yellow" and "Green" offspring result.
    5.  Simulates 4 specific offspring using a random generator.
    6.  Updates the text on the screen and opens the detailed table dialog.
*   **When called:** When the user clicks the "Cross" button.

### Method name: `showPunnettTable`
*   **Type:** `private`
*   **Return value:** `void`
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `punnett` | `String[][]` | The 2x2 grid of calculated genotypes. |
    | `gametes1` | `String[]` | Genetic cells from parent 1. |
    | `gametes2` | `String[]` | Genetic cells from parent 2. |
*   **What does it do:** Creates a pop-up window (Dialog) that shows a visual table of the cross. It colors the cells based on the genotype and allows clicking on cells for details.
*   **When called:** At the end of the `performCrossing` calculation.

### Method name: `getGametes`
*   **Type:** `private`
*   **Return value:** `String[]` (an array of two letters)
*   **What does it do:** Takes a genotype (e.g., "Aa") and splits it into two separate units ("A" and "a"). These represent the eggs or sperm of the parent.
*   **What is important to understand:** If the input is "AA", it returns ["A", "A"]. If "aa", it returns ["a", "a"].

________________________________________
## 4. Lifecycle (Activity ONLY)
*   **`onCreate()`:**
    *   **When called:** Once, when the activity is first created.
    *   **What happens:** This is where we prepare the UI and set up the logic. Without this, the screen would be blank and buttons wouldn't work.

________________________________________
## 5. Interface Interaction (UI)
*   **Elements:** `RadioGroup` (selection), `Button` (action), `TextView` (output), `AlertDialog` (details).
*   **Connection:** Uses `findViewById(R.id.name)` to link XML elements to Java code.
*   **Events:** Handles `onClick` events for the main button and table cells.

________________________________________
## 6. Interaction with other components
*   **Dialogs:** Uses `AlertDialog` to show secondary information without leaving the main screen.
*   **Resources:** Accesses `R.layout.dialog_punnett` and `android.R.color` for styling.

________________________________________
## 7. General logic of the class
1.  **Input:** User selects traits and parents.
2.  **Trigger:** User clicks "Cross".
3.  **Calculation:** The class splits genotypes, combines them in all 4 possible ways, and calculates percentages.
4.  **Output:** The screen updates with text and a visual table appears.

________________________________________
## 8. Simplified explanation
**Explanation in simple words:**
Imagine `MainActivity` is like a **Chef in a Genetic Kitchen**. 
1.  The `RadioGroups` are the **ingredients** (parent seeds).
2.  The `buttonCross` is the **Start Button** on the blender.
3.  The `performCrossing` method is the **Recipe**. It takes the seeds, mixes their genes, and predicts what the new plants will look like.
4.  The `AlertDialog` is like the **Serving Plate** where the Chef shows you the beautiful table of results.

**Note for Students:**
Be careful! The code currently has a fixed logic for "Yellow" and "Green" names in the offspring simulation, even if you select "Shape". To improve this, you should change the text labels dynamically based on the selected trait.
