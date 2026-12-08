# CookieQuiz

CookieQuiz is an Android prototype trivia quiz game built with Java and Android Studio. Players answer a fixed set of 5 multiple-choice questions, earn cookies for each correct answer, track their persistent cookie balance across screens, and sign in using Firebase Authentication.


## Features

* **Fixed 5-Question Quiz Flow:** Presents 5 predefined questions with 4 answer options.
* **Cookie Reward System:** Awards cookies for every correct answer and updates the player's total cookie balance.
* **Persistent Balance Across Screens:** Stores the cookie count locally using `SharedPreferences` (including an initial starting balance on first launch) and refreshes the displayed balance across activities.
* **Firebase Authentication:** Supports user account sign-in and account management through Firebase.


## Tech Stack and Build Configuration

* **Language:** Java
* **IDE:** Android Studio
* **Android Gradle Plugin (AGP):** `7.3.1`
* **Gradle:** `7.4`
* **Gradle JDK:** `JDK 11`
* **Target / Emulator API Level:** `Android API 30` (`Android 11`)
* **Backend / Auth:** Firebase Authentication


## Setup and Running

1. **Clone the repository** and open the project folder in **Android Studio**.
2. **Configure Firebase (`google-services.json`):**
   * Configure your `google-services.json` file in the `app/` directory with API key and Project name from your Google Cloud Console project.
3. **Configure Gradle JDK:**
   * Open **Settings / Preferences -> Build, Execution, Deployment -> Build Tools -> Gradle** and set **Gradle JDK** to **JDK 11**.
4. **Sync Gradle:**
   * Click **Sync Project with Gradle Files** and wait for Gradle `7.4` and AGP `7.3.1` to finish syncing.
5. **Run on Emulator or Device:**
   * Create or launch an Android virtual device targeting **API 30** (with virtualization / Windows Hypervisor Platform enabled if running on Windows) and click **Run** or **Debug**.


## Screenshots
![Main Menu](./screenshots/1.main-menu.png)
![Question](./screenshots/3.question.png)
![Wrong Answer](./screenshots/4.wrong-answer.png)
![Result](./screenshots/5.result-screen.png)
![Login](./screenshots/2.login-screen.png)