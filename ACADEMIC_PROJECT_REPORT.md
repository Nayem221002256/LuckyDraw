# Academic Project Report

## Project Title
LuckyDraw Android Application

## Submitted By
- Student Name: ____________________
- Student ID: ____________________
- Department: ____________________
- Course Code/Title: ____________________
- Semester: ____________________

## Submitted To
- Instructor Name: ____________________
- Department: ____________________
- Institution: ____________________

## Submission Date
April 24, 2026

---

## Abstract
This project presents the design and implementation of LuckyDraw, an Android-based lottery-style mobile application developed as an academic software engineering project. The system provides user authentication (registration, login, forgot password), guest access, number selection, draw result generation, and a profile section. The application was built using Java with Android SDK and Gradle, with a responsive UI adjusted for modern phone safe areas (status bar and bottom system navigation). The project demonstrates end-to-end mobile app development including interface design, input validation, local data persistence, activity navigation, and feature integration.

---

## 1. Introduction
Mobile applications are widely used for interactive services such as gaming and lottery simulations. This project was developed to practice Android application architecture, UI design, local storage, and event-driven programming. LuckyDraw simulates a lightweight lucky draw game in which users choose numbers and check results against predefined winning numbers.

---

## 2. Objectives
The main objectives of the project are:
1. Develop a complete Android application with multiple screens and functional navigation.
2. Implement user account operations: registration, login, and password reset.
3. Provide a number-based lucky draw mechanism with result visualization.
4. Ensure the UI is responsive and properly adjusted to different phone displays.
5. Apply validation logic for user inputs and authentication workflows.

---

## 3. Scope of the Project
The project includes:
- Entry screen (login, register, continue as guest)
- Registration and password reset modules
- Home screen with number selection (1 to 50)
- Lucky draw result screen with winning and selected number display
- Profile screen
- Local credential storage via SharedPreferences

The project does not include:
- Online server/database integration
- Real payment or wallet transactions
- Multi-user remote synchronization

---

## 4. Tools and Technologies
- Programming Language: Java
- Platform: Android
- IDE: Android Studio
- Build System: Gradle (Kotlin DSL)
- UI: XML Layouts
- Data Storage: SharedPreferences
- Minimum SDK: 27
- Target SDK: 36
- Compile SDK: 36
- Java Compatibility: Java 11
- Gradle Wrapper: 8.13
- Android Gradle Plugin: 8.13.2

---

## 5. System Architecture and Modules
The application follows a multi-activity architecture.

### 5.1 Entry Module
- MainActivity handles login, register navigation, forgot password navigation, and guest mode.
- Validates empty inputs and credential correctness.
- Shows clear messages such as wrong password and unknown account.

### 5.2 Authentication Module
- AuthManager is a helper class for local credential operations:
  - register()
  - hasRegisteredUser()
  - isIdentifierRegistered()
  - isCorrectPassword()
  - validateLogin()
  - resetPassword()
- Stores account details in SharedPreferences.

### 5.3 Registration Module
- RegisterActivity collects user details:
  - Full name
  - Phone/Email
  - Password
  - Confirm password
- Includes validation for empty fields, minimum password length, and password match.

### 5.4 Forgot Password Module
- ForgotPasswordActivity updates password using registered phone/email.
- Includes validation and success/failure feedback.

### 5.5 Home Module
- HomeActivity allows users to select draw numbers from 1 to 50.
- Selection constraints:
  - No duplicate numbers
  - Maximum 5 selections
- Supports actions:
  - Buy Ticket
  - View Results
  - Bottom navigation (Home, Results, Profile)
  - Notification tap interaction

### 5.6 Result Module
- ResultActivity displays:
  - Winning numbers
  - User selected numbers
  - Win/Lose message
- Winning numbers are fixed as: 07, 14, 22, 35, 40
- Exact match logic determines winning status.
- Includes Play Again flow.

### 5.7 Profile Module
- ProfileActivity displays basic user profile details and back navigation.

---

## 6. Key Functional Requirements Implemented
1. User can register with valid details.
2. User can login with correct credentials.
3. Wrong password shows explicit error message.
4. User can reset password using registered identifier.
5. User can continue as guest.
6. User can select draw numbers between 1 and 50.
7. Result screen compares selected numbers with winning set.
8. UI adjusts to phone safe-area insets (top and bottom).

---

## 7. User Interface and Responsiveness
The project emphasizes clean and readable UI:
- High-contrast text and improved font readability
- Deep blue call-to-action buttons
- Card-based screen layouts
- Safe-area adjustments for notched phones and gesture navigation devices
- Consistent visual structure across Entry, Home, Result, and Profile screens

---

## 8. Validation and Error Handling
Implemented validation rules include:
- Empty field checks for login/register/reset
- Password length validation
- Password and confirm password matching
- Account existence checks
- Wrong password specific feedback
- Number selection limit checks

---

## 9. Testing and Build Verification
Testing was performed through:
1. Functional testing of each screen workflow
2. Navigation testing between activities
3. Input validation testing using valid/invalid data
4. Build verification using assembleDebug

Result:
- Project builds successfully with no compile errors.

---

## 10. Challenges Faced and Solutions
### Challenge 1: UI misalignment on some phones
- Cause: status/navigation bar overlap
- Solution: applied WindowInsets handling in major activities.

### Challenge 2: Ambiguous login error messages
- Cause: generic invalid credential handling
- Solution: separated identifier and password checks to show clear wrong password message.

### Challenge 3: Inconsistent button readability
- Cause: low-contrast styling
- Solution: switched to deep blue solid button background and stronger text contrast.

---

## 11. Limitations
- Authentication data is local (SharedPreferences), not encrypted server-side storage.
- No backend API integration.
- No real draw randomness history persistence.
- No role management or advanced user profile features.

---

## 12. Future Work
1. Integrate Firebase or REST backend for cloud-based user management.
2. Encrypt sensitive data and adopt secure authentication practices.
3. Add draw history, statistics, and leaderboard.
4. Implement push notifications for new draw events.
5. Add multilingual support and accessibility enhancements.

---

## 13. Conclusion
LuckyDraw successfully demonstrates a complete Android academic project with practical modules including authentication, input validation, local data persistence, activity navigation, and responsive UI design. The project meets its core objectives and provides a strong foundation for future enhancement into a production-ready mobile solution.

---

## 14. References
1. Android Developers Documentation: https://developer.android.com/docs
2. Gradle User Guide: https://docs.gradle.org/
3. Java Documentation: https://docs.oracle.com/en/java/

---

## Appendix A: Project File Highlights
- Main entry and login flow
- Authentication helper class
- Registration and forgot password activities
- Home, result, and profile screens

(You can add screenshots and code snippets here before final submission.)
