# Android Apps: From Wireframe to Working App

> **Year 2, Semester 1 university coursework.** This is earlier work from my second year, not a current project.

Three small Android apps I designed and built for the **Mobile Web Application Development** module (CP5CS93E) at the University of West London (RAK campus).

The point of this repo isn't the size of the apps. It shows the process I follow: **plan the screen, build it, test it, find what breaks, and fix it.**

▶ **Demo video:** https://youtu.be/YuQcz0A3fFE (it also shows a fourth app that isn't included in this repo)

---

## At a glance

| App | What it does | What it shows |
|---|---|---|
| [Pet Selector](pet-selector/) | Buttons change the background colour and the picture shown | Planning a simple interaction, adding a "Reset" after testing showed users could get stuck |
| [Weight Converter](weight-converter/) | Converts between 7 weight units | Input validation, so empty or invalid input can't crash the app |
| [Login & Register](login-register-sqlite/) | Create an account, sign in, see a welcome screen | Saving data in a local database (SQLite), blocking duplicate usernames, form validation |

**Tools:** Figma with AI assistance (wireframes), Android Studio, Java, XML layouts, SQLite

---

## How I worked

1. **Wireframes first.** I sketched my ideas, then used AI to help turn the sketches into wireframes in Figma.
2. **Build.** I turned each wireframe into an Android layout and connected it to Java logic.
3. **Test and fix.** I tried to break each app, then fixed what I found. Most of the improvements below came from testing, not from the original plan.

---

## 1. Pet Selector

| Wireframe | Design | Running app, after "Reset" |
|---|---|---|
| <img src="docs/images/pet-selector-wireframe.png" width="170"> | <img src="docs/images/pet-selector-design.png" width="170"> | <img src="docs/images/pet-selector-reset.png" width="170"> |

**Problem found in testing:** once a user picked an option, there was no way back to the start.
**Fix:** I added a **Reset** button that restores the starting state, so the user is never stuck.

*The original coursework version used pet photos. I replaced them with simple drawings here because I had no record of their source or licence.*

## 2. Weight Converter

| Wireframe | Design | Working app |
|---|---|---|
| <img src="docs/images/weight-converter-wireframe.png" width="170"> | <img src="docs/images/weight-converter-design.png" width="170"> | <img src="docs/images/weight-converter-result.png" width="170"> |

**Problem found in testing:** pressing *Convert* with an empty box crashed the app.
**Fix:** the app now checks the input first and shows a clear message ("Please enter a value") instead of crashing. The keyboard is also limited to numbers only.

## 3. Login & Register (SQLite database)

| Register wireframe | Register screen | Login screen | Welcome screen |
|---|---|---|---|
| <img src="docs/images/register-wireframe.png" width="170"> | <img src="docs/images/register-screen.png" width="170"> | <img src="docs/images/login-screen.png" width="170"> | <img src="docs/images/welcome-screen.png" width="170"> |

- Accounts are saved in a local database, so they stay after the app is closed.
- **Duplicate usernames are blocked.** Before saving a new account, the app checks whether the username already exists.
- **Year of birth is a dropdown, not a text box**, so users can't enter an impossible date.
- **The form scrolls.** Testing on a small screen showed the keyboard was hiding the buttons.

---

## What I'd improve now

- **Passwords are stored as plain text** in the Login app. A real app should hash them.
- **Database cursors aren't closed** after each query. That's a small resource leak I'd fix.
- **The test files are still Android Studio's defaults.** I tested by hand. Next time I'd write a short test plan and automated tests for the conversion maths and the duplicate-username check.

## Use of AI

- **Wireframes:** I made the sketches, and AI helped refine them into the finished Figma wireframes.
- **Code:** I wrote the app logic myself and used Google Gemini to fix specific errors and check syntax.
- **Publishing:** I used Claude to help prepare this repo, including this README and the replacement pet drawings.

---

## Running the apps

Open any one app folder (for example `weight-converter/`) in Android Studio and press **Run**. Each folder is a separate Android Studio project.

*Year 2, Semester 1 coursework, CP5CS93E, University of West London (RAK campus).*
