# Design Document

**Author**: Yeahwon Lee/Team134

## 1 Design Considerations

### 1.1 Assumptions

- The system is designed as a single-user application, meaning there’s no need for multi-user support, authentication, or cloud storage. 
- All job details and settings are entered manually by the user—there are no integrations with external job databases or APIs. 
- The app does not save data between sessions, so job offers and comparison settings exist only during runtime. 
- The cost of living index is treated as an integer and is used to adjust salary and bonus values for fair comparisons. 
- Comparison settings are integer-based weights (0-9), defaulting to 1 if left unchanged. 
- Users can compare only two jobs at a time, with rankings based on a predefined Job Score (JS) formula. 
- The UI is designed to be simple and user-friendly but does not include advanced UI/UX features like animations or real-time updates.

### 1.2 Constraints

- The app is built as a standalone system, running locally on a desktop or mobile device without external dependencies.
- No database or cloud storage is used, meaning all data is lost when the app is closed.
- User input validation is minimal, assuming that valid numerical values are entered for salaries, benefits, and comparison settings.
- Job entries follow a fixed structure with predefined attributes (title, company, salary, benefits, etc.), and users cannot add custom attributes.
- The Job Score calculation method is fixed, allowing users to adjust weights but not modify the formula itself.

### 1.3 System Environment

- The system runs on a standard personal computer or mobile device without requiring significant processing power.
- A minimum screen resolution of 1024x768 is expected for proper UI display.
- The app is designed as a self-contained desktop or mobile application, with no need for external API calls or online data storage.
- The final implementation will follow object-oriented design principles, but the design itself remains implementation-neutral.

## 2 Architectural Design

### 2.1 Component Diagram

![component-diagram.png](../Design-Team/component-diagram.png)

- The system consists of three main components:
    - JobsAppMainMenu – Serves as the main entry point, handling user interactions and managing job data.
    - Job – Stores job-related details and computes the adjusted salary and job score.
    - ComparisonSettings – Holds user-defined weight values for job comparisons. 
- JobsAppMainMenu depends on Job and ComparisonSettings to compare and rank job offers.
- Job depends on ComparisonSettings to compute a job score that will be used to rank job offers
- The design keeps job-related data and comparison logic separate, ensuring modularity and flexibility. 
- Since the system is simple and self-contained, the component diagram only shows internal dependencies between these three core components.

### 2.2 Deployment Diagram

A deployment diagram is not necessary because the system runs as a standalone application on a single device. There are no distributed components, external servers, or database connections.
The app operates entirely on the user’s local machine, meaning all data is stored in memory and is lost when the application is closed. No additional network configurations or cloud-based services are required.

## 3 Low-Level Design

### 3.1 Class Diagram

![design-team.png](../Design-Team/design-team.png)

- The system is structured around three key classes:
    - Job – Stores job attributes such as title, company, location, salary, and benefits. It also computes adjusted salary and job score based on the cost of living and user-defined weights in ComparisonSettings.
    - ComparisonSettings – Holds integer weights (0-9) that determine the relative importance of salary, bonus, and benefits in the job comparison process. 
    - JobsAppMainMenu – Serves as the main controller, allowing users to enter job details, manage job offers, adjust comparison settings, and compare ranked job offers. 
- Each job instance contains fixed attributes for salary and benefits, ensuring consistency across all comparisons.
- The comparison logic is encapsulated within the computeJobScore() method, which uses the weight values from ComparisonSettings to generate a ranked list of jobs.

### 3.2 Other Diagrams

A sequence diagram could be useful to illustrate how job comparisons are performed:
![sequence-diagram.png](../Design-Team/sequence-diagram.png)

Since the system does not involve complex state transitions, a state diagram is not necessary. The app remains in one of four states: entering a current job, entering job offers, adjusting settings, or comparing jobs.

## 4 User Interface Design

![ui-mockup.png](../Design-Team/ui-mockup.png)

For a full resolution, visit: https://www.figma.com/design/fsqvpkl40EVkAg7GgeSNv3/Job-Compare-App-UI-Mockup?node-id=0-1&t=OAbtz698gcSw58bE-1
