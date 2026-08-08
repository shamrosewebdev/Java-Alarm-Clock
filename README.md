# ⏰ Java Multithreaded Alarm Clock

A robust, console-based multithreaded alarm clock application built in Java. It allows users to set specific alarm times, runs a real-time background clock display, triggers custom audio alerts using Java's Sound API, and handles user input seamlessly.

---

## 🚀 Features

* **Multithreading:** Runs background timing threads (`Runnable`) independently of the main application thread so the console remains responsive.
* **Real-Time Clock Display:** Continuously prints and updates the current live time in the console using carriage returns (`\r`) for a clean single-line clock effect.
* **Audio Playback:** Automatically loads and plays `.wav` audio files using `AudioInputStream` and `Clip` when the alarm goes off.
* **Interactive Controls:** Safely waits for user confirmation (pressing `ENTER`) to stop a ringing alarm without crashing background threads.

---

## 🛠️ Tech Stack & Concepts Used

* **Java (Core):** Object-Oriented Programming principles, Generics, and Enums.
* **Concurrency / Multithreading:** `Thread`, `Runnable`, `Thread.sleep()`, and thread execution lifecycles.
* **Java Sound API:** `AudioSystem`, `AudioInputStream`, and `Clip` for handling hardware audio buffers.
* **Input Management:** `java.time.LocalTime` for precise time comparisons and `java.util.Scanner` for console controls.

---

## ⚙️ How to Run Locally

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/shamrosewebdev/Java-Alarm-Clock.git](https://github.com/shamrosewebdev/Java-Alarm-Clock.git)
