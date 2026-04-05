# Legally RAG Test App

A modern, lightweight Android application that serves as the chat interface for **Legally RAG** – an AI-powered legal assistant. The app is built natively using Android XML/Kotlin to demonstrate a fast, seamless conversational UI experience.

## Features

- **Custom Chat Interface:** Elegant messaging layout featuring user chat bubbles (right-aligned, Red) and AI response bubbles (left-aligned, White).
- **Responsive Layouts:** Developed with `ConstraintLayout` to dynamically support a wide range of mobile devices.
- **Material Design:** Standardized modern Material Design toolbar and input layouts.
- **Asynchronous UI Simulation:** Out of the box, the chat functionality handles UI interactions with delayed mock responses, emulating real network latency when querying an AI Model.

## Tech Stack

- **Language:** Kotlin
- **UI Framework:** Standard Android View System (XML)
- **Minimum SDK:** 24 (Android 7.0)
- **Target SDK:** 36

## Interface Colors & Theming
- **User Messages:** Crimson Red Background `#E53935` w/ White text.
- **AI Messages:** Pure White Background w/ light Gray borders and Dark text (`#212121`).
- **Main Background:** Light Gray `#F5F5F5` to provide enough contrast between messages.
- **Header Toolbar:** Solid Black with White Titles.

## Getting Started

1. Open the project inside **Android Studio**.
2. Sync the project with Gradle files.
3. Build the project to resolve dependencies.
4. Run the application on an Android Emulator or directly on a physical device.

## Next Steps / Integrations
To convert this into a fully functional product, you'll want to wire the backend API service directly into the `btnSend.setOnClickListener()` block inside `MainActivity.kt`. Replace the mock response with a network call (e.g., Retrofit / Ktor) to your Legally RAG AI backend.
