# 📚 Akshara-Deepa Tutor

> **MindMatrix VTU Internship Program — Project #89**  
> An Android app that helps 10th standard (SSLC) students self-study smarter.

---

## 📖 About the Project

**Akshara-Deepa Tutor** is a self-study companion for 10th-grade students, especially those in rural areas where after-school learning is often unguided. The app turns the syllabus into a **"Mission Map"** — tracking progress, identifying weak areas, and keeping students motivated with daily goals.

---

## ✨ Features

| Feature | Description |
|---|---|
| 🚀 Splash Screen | Animated launch screen with app branding |
| 🔐 Login Screen | Student name and class entry on first launch |
| 🏠 Home Dashboard | Subject cards with progress bars and quick actions |
| 📋 Syllabus Tracker | Chapter checklist with checkboxes for each subject |
| 📝 Quiz Module | 5 MCQ questions per subject with 30s timer |
| 📊 Strength Map | Spider web (radar) chart showing subject mastery |
| 💪 Result Analysis | Strong ✅ / Average ⚠️ / Needs Work ❌ indicators |
| 📅 Daily Goal | Suggested chapter to complete each day |
| 🤖 Doubt Assistant | Ask study questions and get instant answers |

---

## 📱 App Flow

```
Splash Screen
      ↓
Login Screen (first time only)
      ↓
Home Dashboard
      ↓
Select Subject → View Chapters (Syllabus Tracker)
      ↓
Take Quiz (5 MCQs with timer)
      ↓
View Score + Answer Review
      ↓
Check Strength Map (Strong/Weak analysis)
```

---

## 🛠️ Tech Stack

| Component | Technology |
|---|---|
| Language | Kotlin |
| IDE | Android Studio |
| Database | Room Database (SQLite) |
| Architecture | MVVM (ViewModel + LiveData + Repository) |
| UI Components | RecyclerView, CardView, ProgressBar, RadioGroup |
| Chart | MPAndroidChart (Radar/Spider Web chart) |
| Min SDK | API 24 (Android 7.0) |
| Target SDK | API 34 (Android 14) |

---

## 📂 Project Structure

```
com.navya.aksharadeepaturor
├── adapter
│   ├── SubjectAdapter.kt       # RecyclerView adapter for subjects
│   └── ChapterAdapter.kt       # RecyclerView adapter for chapters
├── database
│   ├── AppDatabase.kt          # Room database instance
│   └── SubjectDao.kt           # Data access object (queries)
├── model
│   ├── Subject.kt              # Subject entity
│   ├── Chapter.kt              # Chapter entity
│   ├── Question.kt             # Question entity
│   └── QuizResult.kt           # Quiz result entity
├── repository
│   └── AppRepository.kt        # Data layer abstraction
├── ui
│   ├── SplashActivity.kt       # Launch screen
│   ├── LoginActivity.kt        # Student login
│   ├── ChapterActivity.kt      # Syllabus tracker
│   ├── QuizActivity.kt         # Quiz module
│   └── StrengthMapActivity.kt  # Strength analysis
├── viewmodel
│   └── MainViewModel.kt        # ViewModel for data operations
└── MainActivity.kt             # Home dashboard
```

---

## 📚 Subjects Covered

- **Science** — Chemical Reactions, Acids & Bases, Metals & Non-Metals, Carbon Compounds, Life Processes
- **Mathematics** — Real Numbers, Polynomials, Linear Equations, Quadratic Equations, Arithmetic Progressions
- **Social Studies** — Nationalism in India, Power Sharing, Federalism, Money & Credit, Globalization
- **English** — A Letter to God, Nelson Mandela, Two Stories about Flying, Anne Frank's Diary, Glimpses of India

---

## 🤖 Doubt Assistant — Supported Topics

The built-in Doubt Assistant can answer questions on:
- Photosynthesis
- Newton's Laws
- Acids & Bases
- HCF & LCM
- Democracy & Federalism
- Carbon, Ohm's Law
- Pythagoras Theorem
- Quadratic Equations
- And more!

---

## 🚀 Getting Started

### Prerequisites
- Android Studio (latest version)
- JDK 17
- Android device or emulator (API 24+)

### Installation

1. Clone the repository:
```bash
git clone https://github.com/yourusername/AksharaDeepaTutor.git
```

2. Open in Android Studio:
   - File → Open → Select the project folder

3. Sync Gradle:
   - Click **Sync Now** when prompted

4. Run the app:
   - Connect a device or start an emulator
   - Click **▶ Run**

---

## 🎯 Impact Goals

- **Quality Education** — Standardizing the self-study process for rural students
- **Digital Literacy** — Introducing students to data-driven learning early
- **Improved Results** — Reducing school dropout rates by catching learning gaps early

---

## ✅ Success Criteria

- [x] Progress bar updates instantly across subject categories
- [x] Quiz has a timer and "Review Answer" section
- [x] App works 100% offline once data is loaded
- [x] Strength/Weakness analysis after quiz completion
- [x] Daily goal suggestion based on pending chapters

---

## 👩‍💻 Developer

**Navya**  
VTU Internship Program — MindMatrix  
Project Title: Android App Development using GenAI — Akshara-Deepa Tutor (Education)

---

## 📄 License

This project was built as part of the MindMatrix VTU Internship Program.

---

*Made with ❤️ for rural students across India 🇮🇳*
