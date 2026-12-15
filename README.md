# RideEase - Ride Booking System (Assignment 4 Extension)

**Student Name:** Haseeb  
**Student ID:** 24-A-1031  
**Course:** Android Application Development (Java + XML)  

---

## Project Overview
**RideEase** is an advanced Android ride booking application built using Java and XML layouts. Extending Assignments 2 & 3, **Assignment 4** integrates robust offline local storage (`SQLite` & `SharedPreferences`), asynchronous external API integration (`HttpURLConnection` GET/POST), and a fully functional Mini Browser (`WebView`).

---

## Assignment 4 New Features & Technical Implementation

1. **Offline Storage (`SQLite` & `SharedPreferences`)**
   - **`SQLiteOpenHelper` (`RideDatabaseHelper.java`)**: Manages local storage for active and history ride records. The app loads and displays locally saved rides when offline.
   - **`SharedPreferences` (`SessionManager.java`)**: Manages user session state and authentication settings locally.

2. **External API Demo & Networking**
   - **Background Threading**: All network operations run off the main UI thread using `Executors.newSingleThreadExecutor()`.
   - **GET Request**: The "Sync API Rides" button fetches sample posts from `https://jsonplaceholder.typicode.com/posts?_limit=5` and stores/displays them locally.
   - **POST Request**: Demonstrates sending ride booking data to `https://jsonplaceholder.typicode.com/posts` via `HttpURLConnection`.
   - **Permission**: Configured `<uses-permission android:name="android.permission.INTERNET" />` in `AndroidManifest.xml`.

3. **Mini Browser Activity (`BrowserActivity.java`)**
   - Implements a dedicated Mini Browser with a URL input field, **Go**, **Back**, **Forward**, and **Reload** controls powered by `WebView`.
   - Accessible directly via the Navigation Drawer.

---

## Postman Testing Instructions for External API

To test the external API endpoints used in RideEase outside the app:
1. **GET Request (Fetch Posts / Sync Rides)**:
   - Method: `GET`
   - URL: `https://jsonplaceholder.typicode.com/posts?_limit=5`
   - Description: Returns a JSON array of sample post objects simulating remote ride/trip updates.
2. **POST Request (Ride Booking Demo)**:
   - Method: `POST`
   - URL: `https://jsonplaceholder.typicode.com/posts`
   - Header: `Content-Type: application/json`
   - Body (JSON):
     ```json
     {
       "title": "RideBooking",
       "body": "Haseeb 24-A-1031 RideEase",
       "userId": 1
     }
     ```
   - Description: Simulates sending booking confirmation data to a backend server.

---

## Preserved Assignments 2 & 3 Features
- Splash, Login, Register, Forgot Password, and Reset Password activities with input validation.
- Dashboard with Tabs (`Home`, `My Rides`, `Ride History`) and Navigation Drawer.
- Context Menus & Popup Menus for ride items.

---

## Navigation Flow Diagram

```mermaid
graph TD
    Splash[SplashActivity] --> Login[LoginActivity]
    Login -->|Success| Dashboard[DashboardActivity / Tabs & Drawer]
    Dashboard --> TabHome[Home Tab - Grid]
    Dashboard --> TabMyRides[My Rides Tab - SQLite + API Sync]
    Dashboard --> TabHistory[Ride History Tab]
    Dashboard --> Browser[Mini Browser Activity - WebView]
    Dashboard --> Drawer[Navigation Drawer]
    Drawer --> Browser
    Drawer --> Profile[ProfileActivity]
    Drawer --> Logout[Logout -> Login]
```
