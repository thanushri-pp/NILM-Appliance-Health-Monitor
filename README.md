# ⚡ NILM – Intelligent Appliance Health Monitor

An IoT and Machine Learning-based mobile application designed to monitor electrical appliances, analyze energy consumption, and identify possible appliance health issues.

## 📌 Project Overview

**NILM (Non-Intrusive Load Monitoring)** is a technology that identifies and estimates the energy consumption of individual appliances using the combined electrical signals measured at a central point.

This project aims to combine IoT sensors, Machine Learning, and an Android application to provide intelligent appliance monitoring and energy insights.

## 🎯 Objectives

- Monitor appliance electricity consumption.
- Identify appliance ON/OFF status using Machine Learning.
- Detect unusual appliance behaviour.
- Provide appliance health insights.
- Offer an AI-powered assistant for user queries.
- Help users understand and manage energy usage.

## 🛠️ Technologies Used

| Component | Technology |
|---|---|
| Mobile Application | Android Studio, Kotlin |
| UI | Jetpack Compose |
| Backend | Python, FastAPI |
| Machine Learning | Python, Scikit-learn |
| AI Assistant | Groq API |
| IoT Hardware | ESP32 and electrical sensors |
| Database | To be integrated |

## ✨ Key Features

- **Appliance Monitoring:** View appliance information and monitoring status.
- **Energy Analysis:** Understand appliance energy consumption.
- **Machine Learning:** Predict appliance operating status.
- **Health Monitoring:** Identify potential abnormal behaviour.
- **AI Assistant:** Get appliance-related guidance through an AI-powered chat interface.
- **Mobile Dashboard:** Access monitoring information through an Android application.

## 🏗️ System Architecture

1. IoT sensors collect electrical measurements.
2. Sensor data is processed by the backend.
3. Machine Learning analyzes appliance behaviour.
4. The backend provides processed information to the Android application.
5. Users view appliance information and interact with the AI assistant.

## 📂 Project Structure

```text
NILM-Appliance-Health-Monitor/
│
├── app/                 # Android application
├── backend/             # FastAPI backend
├── ml/                  # Machine Learning models
├── gradle/              # Gradle configuration
├── README.md
└── .gitignore
```

## 🚀 Project Status

Currently under development.

The project is being developed as an academic project, with IoT integration, database connectivity, Machine Learning integration, and application features being progressively developed and tested.

## 👩‍💻 Team

Developed by a team of four BE Computer Science and Engineering students.

## 🔮 Future Enhancements

- Real-time IoT sensor integration.
- Support for multiple household appliances.
- Advanced appliance fault detection.
- Repair service recommendations.
- Detailed energy consumption reports.
- Improved AI-based appliance health analysis.

---

**NILM – Making Appliance Monitoring Smarter! ⚡**
