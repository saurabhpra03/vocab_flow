# VocabFlow

VocabFlow is an Android application built with **Jetpack Compose** that helps users expand their vocabulary by providing **10 new words daily** with their Gujarati meanings. The app leverages the **Gemini Flash API** to fetch fresh, relevant words and offers a clean, intuitive UI for a seamless learning experience.

---

## ✨ Features
- **Daily Words**: Get a curated list of 10 new English words with precise Gujarati translations every day.
- **Word History**: View all words from today and previous days to review your learning progress.
- **Offline Access**: Access your daily vocabulary even without an internet connection.
- **Modern UI**: Beautiful, responsive design powered by Jetpack Compose.
- **Fast and Efficient**: Backed by the lightweight and cost-effective Gemini Flash API.

---

## 📸 Screenshots

<p float="left">
  <img src="./screenshots/splash.png" alt="Splash" width="30%" />
  <img src="./screenshots/home.png" alt="Home" width="30%" />
  <img src="./screenshots/history.png" alt="History" width="30%" />
</p>


---

## 🛠️ Technology Stack
- **Platform**: Android
- **Language**: Kotlin
- **UI Toolkit**: Jetpack Compose
- **API**: Gemini Flash API (via Google AI SDK for Android)
- **Data Storage**: Room Database

---

## 🔧 Set Up the Gemini Flash API

To run this project, you'll need to add your own Gemini API key:

1. **Get an API Key**  
   Visit [Google AI Studio](https://aistudio.google.com/) and generate a Gemini API key.

2. **Insert Your API Key**  
   Open the `app/build.gradle` file and locate the following line:

   ```gradle
   buildConfigField("String", "GEMINI_API_KEY", "\"YOUR_GEMINI_API_KEY\"")


## 📄 License
This project is licensed under the [MIT License](LICENSE).
