# 📄 Electricity Bill Calculator – JavaFX

A simple **JavaFX desktop application** that allows users to calculate their monthly electricity bill based on units consumed. The application includes input fields, slab-based bill calculation, a month selector, alerts for bill summary, and a clean UI layout. PDF generation (via PDFBox) can be added optionally.

---

## 🚀 Features

### ✔️ **User Input Fields**

* Customer Name
* Phone Number
* Units Consumed

### ✔️ **Slab-Based Billing**

Electricity bill is calculated using the following slabs:

| Units   | Rate (₹/unit) |
| ------- | ------------- |
| 0–100   | 4.80          |
| 101–200 | 5.80          |
| 201+    | 6.50          |

### ✔️ **Month Selector**

Users can choose the billing month via a ComboBox.

### ✔️ **Summary Popup**

Clicking **Generate Bill** shows a complete bill summary using `Alert`.

### ✔️ **JavaFX UI**

Includes:

* Menu bar
* Buttons (Calculate, Cancel, Generate Bill)
* Image display
* Styled layout with CSS

---

## 📦 Technologies Used

* **JavaFX** – UI creation
* **Apache PDFBox** (imported but not yet used)
* **CSS styling**
* **Java 8+**

---

## 📁 Project Structure

```
src/
 └── application/
      ├── Main.java
      └── application.css
```

---

## ▶️ How to Run

1. Install Java 8+
2. Add JavaFX libraries to your project
3. (Optional) Add Apache PDFBox if enabling PDF generation
4. Run the `Main` class:

```bash
java application.Main
```

---

## 📘 Main Functional Flow

1. User enters:

   * Name
   * Phone Number
   * Units Consumed

2. Selects the billing month.

3. Clicks **Calculate Amount**:

   * Validates input
   * Applies correct rate slab
   * Displays bill amount

4. Clicks **Generate Bill**:

   * Shows a popup containing the full bill details

---

## 📌 To-Do / Future Improvements

* [ ] Add **PDF generation** using PDFBox
* [ ] Add **input validation alerts**
* [ ] Store bills in a database
* [ ] Improve UI layout with VBox/HBox spacing
* [ ] Add print support

---
