# 🚀 Modern DSA Visualizer

A high-performance, real-time Data Structures & Algorithms visualizer built using Java Swing.  
Designed with a modern “Slate UI” aesthetic, this project delivers smooth animations, responsive controls, and an intuitive way to explore core computer science concepts.

---

## 🌟 Highlights

- 🎯 **60 FPS Smooth Rendering**  
  Powered by Graphics2D, anti-aliasing, and gradient effects for a visually rich experience.

- ⚡ **Multi-Threaded Execution**  
  Algorithms run on background threads, ensuring a lag-free UI during complex operations.

- 🎚 **Dynamic Speed Control**  
  Adjust animation speed in real-time using a global slider.

- 🎨 **Modern UI Theme**  
  Clean dark theme with indigo accents and modern fonts (Inter / Segoe UI fallback).

---

## 📊 Supported Visualizations

### 🔢 Sorting Algorithms
- Bubble Sort — Step-by-step comparisons and swaps  
- Selection Sort — Minimum element selection  
- Quick Sort — Pivot-based partitioning  
- Merge Sort — Divide-and-conquer visualization  

---

### 🌲 Tree & Graph Structures
- Binary Search Tree (BST)
  - Insertion  
  - Search  
  - Deletion (with inorder successor handling)

- Graph Traversals
  - BFS (Breadth-First Search)  
  - DFS (Depth-First Search)  
  - Real-time node and edge tracking  

---

### 🏗 Linear Data Structures
- Stack
  - Push / Pop operations  
  - Vertical visualization  

- Queue
  - Enqueue / Dequeue  
  - Front & Rear indicators  

---

### 🔁 Recursion
- Factorial Visualization
  - Displays recursive call stack  
  - Helps understand function execution flow  

---

## 🛠 Tech Stack

- Language: Java (JDK 11+)
- UI Framework: Swing
- Graphics: Graphics2D (custom rendering)

---

## ⚙️ Getting Started

### ✅ Prerequisites
- Java Development Kit (JDK) 11 or higher

---

### 📥 Installation

```bash
git clone https://github.com/your-username/dsa-visualizer-pro.git
cd dsa-visualizer-pro

🧱 Compile

javac -d bin src/main/Main.java src/structures/*.java src/ui/*.java

▶️ Run

java -cp bin main.Main

----
📂 Project Structure

src/
├── main/                 # Application entry point
├── structures/           # Algorithm logic + rendering
│   ├── DataStructure.java
│   ├── ArrayStructure.java
│   ├── BSTStructure.java
│   └── ...
└── ui/                   # UI Components
    ├── UIConstants.java
    ├── MainFrame.java
    ├── VisualizerPanel.java
    └── Sidebar.java
