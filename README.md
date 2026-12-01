# Kova — Shared Office Space Booking App

Android mobile application built in Java (Android Studio) for managing shared office meeting and seminar room bookings across **Manager** and **Employee** roles.

## Features Implemented
- **Shared Role-Based Login (`activity_main.xml`):** Role selection portal routing users based on access level.
- **Manager Room Dashboard (`activity_manager_rooms.xml`):** Live occupancy overview across all 7 office spaces (5 meeting rooms, 2 seminar rooms) with seating capacities, filter pills, confirmation banners, and quick booking.
- **Manager Requests Queue (`activity_manager_requests.xml`):** Review and approval interface for pending employee booking and cancellation requests.
- **Manager My Bookings (`activity_manager_my_bookings.xml`):** Active reservation management with two-step cancellation confirmation dialogs.
- **Screen Navigation (`MainActivity.java`):** Interactive navigation connecting the login portal and the three-tab Manager bottom bar (`Rooms`, `Requests`, `My Bookings`).

## Tech Stack
- **Language:** Java
- **UI Framework:** Android XML Views with Material Design 3 components
- **Minimum SDK:** API 24 (Android 7.0)
- **Version Control:** Git

## How to Run
1. Clone or extract the `OfficeSpaceBooking` repository.
2. Open the project folder in **Android Studio**.
3. Allow Gradle to sync dependencies.
4. Run the application on an Android emulator or physical device (API 24+).
