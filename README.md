Java Virtual Mouse: Real-Time Color Tracking and Coordinate Mapping
Project Overview
This repository contains a Java-based computer vision application designed to control the system's mouse cursor through real-time color tracking. The project demonstrates the practical application of Object-Oriented Programming (OOP) principles in a hardware-software interaction context, utilizing the OpenCV library via JavaCV.

Technical Architecture
The system is built upon three primary architectural components:

Camera Management: Handles raw frame acquisition and stream lifecycle.

Computer Vision Engine: Processes frames to isolate targets and calculate spatial coordinates.

Input Simulation: Translates calculated coordinates into OS-level mouse events using the Java AWT Robot class.

Core Implementation: ElGozlemcisi and Vibe Coding
The ElGozlemcisi class serves as the analytical core of the application. The development of this class followed a "Vibe Coding" methodology, characterized by an iterative, intent-driven collaboration between the developer and AI.

Technical Decision: Pivot from MediaPipe to OpenCV
During the Vibe Coding process, the initial architecture utilized MediaPipe's hand landmarker models. However, an analysis of latency and dependency stability led to a strategic pivot toward a custom OpenCV implementation. This shift focused on the HSV (Hue, Saturation, Value) color space for several reasons:

Robustness: Improved stability under varying lighting conditions compared to the BGR color space.

Efficiency: Lower computational overhead for real-time processing on standard desktop environments.

Precision: Utilization of spatial moments (Centroid calculation) for stable coordinate tracking.

Technical Details
Color Masking: Employs inRange thresholding to create binary masks for target isolation.

Centroid Calculation: Leverages image moments to determine the weighted center of the detected color mass.

Coordinate Scaling: Implements mathematical mapping to translate camera-space coordinates to the user's display resolution.

Dependencies
Java 

Maven

JavaCV Platform (including OpenCV and JavaCPP)
