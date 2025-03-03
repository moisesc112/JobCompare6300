# Design Document

**Version 2**
*Update Summary: Design documentation was updated to reflect data persistence using SQLite3 and specifies the system environment to be Android. An additional clarification that the job comparison feature of comparing two jobs will be handled by the UI was also added under the Class Diagram section.*

**Author**: Yeahwon Lee (ylee936)

## 1 Design Considerations

### 1.1 Assumptions

- The system is designed as a single-user application, meaning there’s no need for multi-user support, authentication, or cloud storage. 
- All job details and settings are entered manually by the user—there are no integrations with external job databases or APIs. 
- The app does save data between sessions, so job offers and comparison settings are saved using SQLite3. 
- The cost of living index is treated as an integer and is used to adjust salary and bonus values for fair comparisons. 
- Comparison settings are integer-based weights (0-9), defaulting to 1 if left unchanged. 
- Users can compare only two jobs at a time, with rankings based on a predefined Job Score (JS) formula. 
- The UI is designed to be simple and user-friendly but does not include advanced UI/UX features like animations or real-time updates.

### 1.2 Constraints

- The app is built as a standalone system, running locally on a desktop or mobile device without external dependencies.
- SQLite3 database is used to persist data when the app is closed.
- User input validation is minimal, assuming that valid numerical values are entered for salaries and benefits. Validation does exist, however, for comparison settings.
- Job entries follow a fixed structure with predefined attributes (title, company, salary, benefits, etc.), and users cannot add custom attributes.
- The Job Score calculation method is fixed, allowing users to adjust weights but not modify the formula itself.

### 1.3 System Environment

- The system must run on Android devices with a minimum SDK version of 34 (Android 14) and a target SDK version of 34 (Android 14). 
- The app is compatible with Android Studio and requires Java 17 for development. 
- Compile SDK Version should be set to 34 and Java 17 should be used for both sourceCompatibility and targetCompatibility in the project’s build.gradle file. 
- A screen resolution of 1024x768 or higher is recommended for proper UI display. 
- The system should be self-contained and does not require any external API calls or online data storage. 
- The app is designed to work on standard mobile devices, with no need for a constant internet connection. 
- The minimum hardware requirements include a standard Android device or emulator with sufficient processing power to perform the simple encryption tasks locally. 
- The system should be built using the Groovy DSL for Gradle configuration to ensure compatibility with the provided dependencies. 
- The app will run successfully using Gradle Version 8.10.2 and Android Gradle Plugin Version 8.8.0. 
- The app is designed to work within Android’s native development environment and should be built and tested within Android Studio to ensure proper integration with the Android SDK and dependencies.
- The final implementation will follow object-oriented design principles, but the design itself remains implementation-neutral.

## 2 Architectural Design

### 2.1 Component Diagram

![component-diagram.png](component-diagram.png)

- The system consists of three main components:
    - JobsAppMainMenu – Serves as the main entry point, handling user interactions and managing job data.
    - Job – Stores job-related details and computes the adjusted salary and job score.
    - ComparisonSettings – Holds user-defined weight values for job comparisons. 
- JobsAppMainMenu depends on Job and ComparisonSettings to compare and rank job offers.
- Job depends on ComparisonSettings to compute a job score that will be used to rank job offers
- The design keeps job-related data and comparison logic separate, ensuring modularity and flexibility. 
- Since the system is simple and self-contained, the component diagram only shows internal dependencies between these three core components.

### 2.2 Deployment Diagram

A deployment diagram is not necessary for this application, as it runs as a standalone Android app on a single device.
However, the app utilizes SQLite3 to persist the comparison settings and job offers data locally on the device.
There are no distributed components or external servers involved. The data is stored in a local SQLite database, meaning the application can persist data even after it is closed, with all data being stored on the device’s internal storage.
The SQLite database is used to store and retrieve the comparison settings and job offers data, ensuring data is retained between app sessions.
No additional network configurations, cloud-based services, or external databases are required, as the app operates entirely within the local environment of the device with SQLite3 handling the data persistence.

## 3 Low-Level Design

### 3.1 Class Diagram

![design-team.png](../Design-Team/design-team.png)

- The system is structured around three key classes:
    - Job – Stores job attributes such as title, company, location, salary, and benefits. It also computes adjusted salary and job score based on the cost of living and user-defined weights in ComparisonSettings.
    - ComparisonSettings – Holds integer weights (0-9) that determine the relative importance of salary, bonus, and benefits in the job comparison process. 
    - JobsAppMainMenu – Serves as the main controller, allowing users to enter job details, manage job offers, adjust comparison settings, and compare ranked job offers. 
- Each job instance contains fixed attributes for salary and benefits, ensuring consistency across all comparisons.
- The comparison logic is encapsulated within the computeJobScore() method, which uses the weight values from ComparisonSettings to generate a ranked list of jobs.
- The UI will handle the comparison of two selected jobs.

### 3.2 Other Diagrams

A sequence diagram could be useful to illustrate how job comparisons are performed:
![sequence-diagram.png](sequence-diagram.png)

Since the system does not involve complex state transitions, a state diagram is not necessary. The app remains in one of four states: entering a current job, entering job offers, adjusting settings, or comparing jobs.

## 4 User Interface Design

![ui-mockup.png](ui-mockup.png)

For a full resolution, visit: https://www.figma.com/design/fsqvpkl40EVkAg7GgeSNv3/Job-Compare-App-UI-Mockup?node-id=0-1&t=OAbtz698gcSw58bE-1
