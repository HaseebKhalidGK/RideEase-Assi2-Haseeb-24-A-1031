# RideEase - Ride Booking System (Assignment 3 Extension)

**Student Name:** Haseeb  
**Student ID:** 24-A-1031  
**Course:** Android Application Development (Java + XML)  

---

## Project Overview
**RideEase** is an advanced Android ride booking application built using Java and XML layouts. Extending Assignment 2, **Assignment 3** incorporates advanced UI navigation patterns, local data lists, adapters, menus, and interactive list item actions.

---

## Assignment 3 New Features & Technical Implementation

1. **Local Data Source & Adapter (`ListView`)**
   - Implemented a local Java list (`ArrayList<RideItem>`) of sample active and past rides.
   - Used a custom `RideAdapter` extending `ArrayAdapter<RideItem>` to bind ride data to custom card layouts (`item_ride.xml`).

2. **Tabbed Navigation (`TabLayout` + `ViewPager2`)**
   - Integrated `TabLayout` and `ViewPager2` via `ViewPagerAdapter` (FragmentStateAdapter) to seamlessly switch between:
     - **Home**: Dashboard grid modules (Book Ride, My Rides, Ride History, Wallet, Promos, Profile).
     - **My Rides**: Active rides with interactive items.
     - **Ride History**: Completed past rides.

3. **Navigation Drawer (`DrawerLayout` + `NavigationView`)**
   - Added a Navigation Drawer accessible from the action bar toggle.
   - Provides quick access to Book Ride, My Rides, Ride History, Wallet, Profile, and Logout.

4. **Options Menu**
   - Added an options menu in the toolbar with actions: Search, Settings, and About RideEase.

5. **Context Menu & PopupMenu**
   - **Context Menu**: Registered on the ListView items in the My Rides tab, allowing users to **Edit** or **Delete** ride entries via long-press.
   - **PopupMenu**: Attached to a menu button on each ride item in the adapter, providing quick options (**Edit**, **Delete**, **View Details**).

---

## Preserved Assignment 2 Features
- **Splash & Authentication Screens**: Splash, Login, Register, Forgot Password, and Reset Password activities with robust input validation.
- **Explicit Intents**: Seamless navigation across activities with data passing and state management.
- **Resource Management**: Default strings, light/dark theme colors (`values-night/colors.xml`), and vector drawables (`ic_car`, `ic_route`, `ic_history`, `ic_wallet`, `ic_gift`, `ic_person`).

---

## Navigation & UI Flow Diagram

```mermaid
graph TD
    Splash[SplashActivity] --> Login[LoginActivity]
    Login -->|Success| Dashboard[DashboardActivity / Tabs]
    Login --> Register[RegisterActivity]
    Login --> Forgot[ForgotPasswordActivity]
    Dashboard --> TabHome[Home Tab - Grid]
    Dashboard --> TabMyRides[My Rides Tab - ListView + Context/Popup Menus]
    Dashboard --> TabHistory[Ride History Tab]
    Dashboard --> Drawer[Navigation Drawer]
    Drawer --> Book[BookRideActivity]
    Drawer --> Profile[ProfileActivity]
    Drawer --> Logout[Logout -> Login]
```
