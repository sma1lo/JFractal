# JFractal
A real-time [Julia Set](https://en.wikipedia.org/wiki/Julia_set) fractal visualizer written in Java Swing with dynamic HSB color mapping and continuous parameter drift.

<p align="center">
  <img src="assets/25.png" alt="JFractal Preview" width="80%">
  <br>
  <sub>More generated fractal samples are available in the <a href="assets/">assets/</a> directory.</sub>
</p>

---

## Features

* **Parameter Space Exploration:** Complex parameter `c` drifts smoothly and jumps to new coordinates every 9–13 seconds to generate distinct fractal geometries.
* **HSB Escape-Time Coloring:** Maps escape velocity, iteration depth, and time-based hue shifts into smooth color gradients.
* **Adaptive Iteration Depth:** Dynamically scales iteration limits (55–85 steps) to balance visual detail and frame rate.
* **Real-Time Rendering:** Per-pixel software rendering at ~35 FPS (28 ms tick interval) with automatic aspect-ratio scaling across any screen resolution.

---

## Build & Run

```bash
git clone https://github.com/sma1lo/JFractal.git && cd JFractal
./gradlew run
```
