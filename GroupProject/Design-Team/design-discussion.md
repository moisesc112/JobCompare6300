# Design 1
![design-1-jgreene88.png](design-1-jgreene88.png)
## Pros
1. Very detailed, even breaking it down to the implementation level of things
2. This level of detail is complemented by the main menu object and the actions/objects that spawn from it
## Cons
1. The diagram may be too focused on implementation rather than the "big picture": There's no need for highlighting a save and load function
2. Neglected the possibility of current job being empty and can still compare job offers.

# Design 2
![design-2-mcastro60.png](design-2-mcastro60.png)
## Pros
1. It gives a clear breakdown of all the different objects in the requirements and their implementations.
2. The number of possible instances of each class is labeled.
3. The boolean hasOffersEntered seems useful

## Cons
1. Should some of the variables in the Job class be public if classes like the JobScoreCalculator and CompareJobManager are technically using them?
2. Not sure if JobScoreCalculator should be a separate class instead of a method within the Job Class?
3. I feel like we also need to specify here that it is possible not to have a CurrentJob present
4. Money Utility class might be unnecessary and can just be represented with an Integer or Float instead. 

# Design 3
![design-3-ylee936.png](design-3-ylee936.png)
## Pros
1. Simple and leaves out implementation-specific details, including GUI components which are not necessary for a UML class diagram

## Cons
1. Entry point can be better renamed to JobsAppMainMenu to clearly identify where the main menu is located
2. listJobOffers() can be better renamed to compareRankedJobOffers() to easily identify the job comparison feature of the requirements
3. Can remove the unnecessary CRUD task of deleteJobOffer()

# Design 4
![design-4-spattanaik32.png](design-4-spattanaik32.png)
## Pros
1. Shows all the required elements and all the functionalities the app must have
## Cons
1. having separate classes for standalone items in the diagram like ReturnToMainMenu, JobScore, YearlySalaryAdj, HealthInsurance , etc, might be unnecessary-- they can be represented as methods or derived values perhaps?
2. The arrow from ComparisonAdjustment to JobScore might be flipped-- I'd argue the JobScore "uses" the ComparisonAdjustment
# Team Design
![design-team.png](design-team.png)
## Commonalities
    All individual designs shared three basic classes: a Job class, a ComparisonSettings class, and an entry point class that contains the functions that a user would have access to on the Main Menu.
    The ComparisonSettings and Job class across all diagrams also contained the same attributes as specified in the requirements.
## Differences
    Each diagram differed on the level of detail that was shown. Unlike the team design, most of the individual diagrams were a lot more implementation-focused.
    In order to stay implementation neutral for the UML class diagram, we opted for a simpler diagram that left out specific GUI-related implementations and methods, such as CRUD-related tasks to save or delete certain instances.
    Some of the individual diagrams also included standalone classes that were better classified as attributes within a larger class or utility classes that were better left out considering the Job App's functionalities. 

# Summary
The learning outcome from this meeting was simplicity is key to a UML design doc. With the design we came up with, functions and objects are compacted into just 3 objects. Another learning outcome was scheduling and team work. Despite living in different timezones, we were able to agree upon a meeting time that fit out schedules. In that meeting, we had unique perspectives on the design-doc which broadened our horizons and clarified requirements at the same time
