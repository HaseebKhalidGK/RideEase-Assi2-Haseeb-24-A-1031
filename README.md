# RideEase - Ride Booking System (Assignment 2)

**Student Name:** Haseeb  
**Student ID:** 24-A-1031  
**Course:** Android Application Development (Java + XML)  

---

## Project Overview
**RideEase** is a fully functional Android ride booking application developed using Java and XML layouts. It fulfills all requirements for Assignment 2, including required authentication and management screens, explicit intents, robust input validation, and adaptive resource styling (including light and night mode support).

---

## Implemented Screens & Features

1. **Splash / Welcome Screen (`SplashActivity`)**
   - Displays app logo, title ("RideEase"), and subtitle.
   - Provides a "Get Started" button navigating to the Login screen using explicit Intents.

2. **Login Screen (`LoginActivity`)**
   - Fields: Email/username and password (`TextInputEditText` with email and password input types).
   - Validation: Checks for empty fields and minimum password length.
   - Navigation: Explicit Intents to `DashboardActivity` (on successful login), `RegisterActivity`, and `ForgotPasswordActivity`.

3. **Register Screen (`RegisterActivity`)**
   - Fields: Full name, email, password, and confirm password.
   - Validation: Ensures all fields are filled, passwords match, and password length meets requirements.
   - Navigation: Explicit Intent back to `LoginActivity`.

4. **Forgot Password Screen (`ForgotPasswordActivity`)**
   - Fields: Email input.
   - Feature: Initiates simulated password recovery and navigates to `ResetPasswordActivity`.

5. **Reset Password Screen (`ResetPasswordActivity`)**
   - Fields: New password and confirm password with validation.
   - Navigation: Returns to `LoginActivity` upon successful update.

6. **Dashboard / Main Module Screen (`DashboardActivity`)**
   - Layout: Uses **GridLayout** with cards representing core ride-booking modules (Book Ride, My Rides, Ride History, Wallet, Promos, and Profile).
   - Header: Displays user greeting and email.

7. **Book Ride Screen (`BookRideActivity`)**
   - Fields: Pickup location and dropoff location with validation.
   - Feature: Initiates driver matching.

8. **Ride History Screen (`RideHistoryActivity`)**
   - Displays past ride logs in styled cards.

9. **Profile & Settings Screen (`ProfileActivity`)**
   - Displays user information and provides a **Logout** button that clears activity stack and returns to `LoginActivity`.

---

## Mandatory Technical Requirements Met

- **Android Resources**: Uses default `strings.xml`, `colors.xml`, and alternative dark mode resources (`values-night/colors.xml`).
- **Layouts Demonstrated**:
  - `ConstraintLayout` (Splash, Login, Register, Forgot Password, Reset Password, Profile, Book Ride, Ride History)
  - `LinearLayout` (Input containers, headers, card contents)
  - `GridLayout` (Dashboard modules)
- **Input Controls**: Appropriate input types (`textEmailAddress`, `textPassword`, `textPersonName`, `textPostalAddress`).
- **Input Validation**: Implemented across Login, Register, Forgot Password, Reset Password, and Book Ride screens with inline error messages.
- **Explicit Intents**: Seamless navigation between all 9 Activities with extra data passing and stack management (`FLAG_ACTIVITY_CLEAR_TOP`).
- **Architecture**: Clean separation of activities, robust Java controllers, and Material Design components.

---

## Navigation Flow Diagram

```mermaid
graph TD
    Splash[SplashActivity] -->|Get Started| Login[LoginActivity]
    Login -->|Login Success| Dashboard[DashboardActivity]
    Login -->|Register| Register[RegisterActivity]
    Login -->|Forgot Password| Forgot[ForgotPasswordActivity]
    Register -->|Account Created| Login
    Forgot -->|Send Code| Reset[ResetPasswordActivity]
    Reset -->|Password Updated| Login
    Dashboard -->|Book Ride| Book[BookRideActivity]
    Dashboard -->|Ride History| History[RideHistoryActivity]
    Dashboard -->|Profile| Profile[ProfileActivity]
    Profile -->|Logout| Login
```
