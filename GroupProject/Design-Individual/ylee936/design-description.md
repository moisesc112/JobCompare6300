# Design Description

## Requirement 1
When the app is started, the user is presented with the main menu, which allows the user to (1) enter or edit current job details, (2) enter job offers, (3) adjust the comparison settings, or (4) compare job offers (disabled if no job offers were entered yet).  
    
    To realize this requirement, I created methods within the JobComparisonApp class to satisfy the four actions after prompts are handled within the GUI.
    (1): editCurrentJob(job: Job): void
    (2): createJobOffer(job: Job): void (optionally, editJobOffer(job: Job): void and deleteJobOffer(job: Job): void) were two additional methods added to handle cases where a user wants to edit or delete an existing job offer's details)
    (3): adjustComparisonSettings(settings: comparisonSettings): void
    (4): compareJobOffers(job1: Job, job2: Job): List<Job> and listJobOffers(): List<Job>

## Requirement 2
When choosing to enter current job details, a user will:
    Be shown a user interface to enter (if it is the first time) or edit all the details of their current job, which consists of:
        Title 
        Company
        Location (entered as city and state)
        Cost of living in the location (expressed as an index)
        Yearly salary
        Yearly bonus
        Tuition Reimbursement ($0 to $15000 inclusive annually)
        Health Insurance ($0-$1000 inclusive + 2% of AYS annually)
        Employee Product/Service Discount (dollar amount up to 18% of Yearly Salary)
        Child Adoption Assistance (expressed as a lump sum $0 to $30000 inclusive available over 5 years)
    Be able to either save the job details or cancel and exit without saving, returning in both cases to the main menu.

    To realize this requirement, I created the Job class that contains all the listed attributes of a current job.
    After a user is prompted by the GUI to enter in details of their current job, if a user decides to save the job details, the method editCurrentJob(job: Job) within the JobComparisonApp class will be called upon. This will update the currentJob instance within the JobComparison App class.
    If a user decides to cancel and exit without saving, no method will be called.
    Navigation is handled by the GUI.

## Requirement 3
When choosing to enter job offers, a user will:
    Be shown a user interface to enter all the details of the offer, which are the same ones listed above for the current job.
    Be able to either save the job offer details or cancel.
    Be able to (1) enter another offer, (2) return to the main menu, or (3) compare the offer (if they saved it) with the current job details (if present).

    After a user is prompted by the GUI to enter in details of a job offer and decides to save the job offer details, the method createJobOffer(job: Job) within the JobComparisonApp class will be called upon. This saves a job to the instance jobOffers within the JobComparisonApp class.
    If a user decides to cancel and exit without saving, no method will be called.
    The GUI will handle prompting the user with (1), (2), or (3).
    When a user chooses option (3) to compare, the method compareJobOffers(job1: Job, job2: Job) within the JobComparisonApp class will be called upon.

## Requirement 4
When adjusting the comparison settings, the user can assign integer weights to:
    Yearly salary
    Yearly bonus
    Tuition Reimbursement
    Health Insurance
    Employee Product/Service Discount
    Child Adoption Assistance
    NOTE: These factors should be integer-based from 0 (no interest/don’t care) to 9 (highest interest). Default value for all weights: 1
    If no weights are assigned, all factors are considered equal.
    The user must be able to either save the comparison settings or cancel both will return the user to the main menu.

    To realize this requirement, I created the ComparisonSettings class that contains all the listed attributes.
    If a user decides to save the comparison settings, the method adjustComparisonSettings(settings: comparisonSettings) within the JobComparisonApp class will be called upon, updating the comparisonSettings instance within the JobComparisonApp class.
    If a user decides to cancel, no method will be called upon.
    Navigation will be handled by the GUI.

## Requirement 5 
When choosing to compare job offers, a user will:
    Be shown a list of job offers, displayed as Title and Company, ranked from best to worst (see below for details), and including the current job (if present), clearly indicated.
    Select two jobs to compare and trigger the comparison.
    Be shown a table comparing the two jobs, displaying, for each job:
        Title
        Company
        Location
        Yearly salary adjusted for cost of living
        Yearly bonus adjusted for cost of living
        Tuition Reimbursement (TR)
        Health Insurance (HI)  
        Employee Product/Service Discount (EPSD)
        Child Adoption Assistance (CAA)
        Job Score - (JS) Calculation shown in Requirement #6
    Be offered to perform another comparison or go back to the main menu.

    To realize this requirement, when a user decides to compare job offers, the  method listJobOffers() within the JobComparisonApp class will be called upon, showing the list of jobs including the current job ranked in order of computedJobScore(settings: comparisonSettings) values, a method within the Job class that returns a job score.
    When a user decides to select two jobs to compare and trigger the comparison, the GUI will handle showing a table with the properties of the two jobs side-by-side with the Job Score computed using the computedJobScore(settings: comparisonSettings) within the Job class. The Job class also contains derived attributes /adjustedSalary and /adjustedBonus to represent the salary and bonus adjusted for cost of living.
    The GUI will handle prompting the user of navigation options.

## Requirement 6
When ranking jobs, a job’s score is computed as the weighted average of:
JS = AYS + AYB + TR + HI + EPSD + (CAA/5)
where:
AYS = Yearly Salary Adjusted for cost of living
AYB = Yearly Bonus Adjusted for cost of living
TR = Tuition Reimbursement ($0 to $15000 inclusive annually)
HI = Health Insurance ($0-$1000 inclusive + 2% of AYS annually)
EPSD = Employee Product/Service Discount (dollar amount up to 18% of Yearly Salary)
CAA = Child Adoption Assistance (expressed as a lump sum available over 5 years)
For example, if the weights are 2 for the yearly salary, 2 for the yearly bonus, 2 for Tuition Reimbursement, and 1 for all other factors, the score would be computed as:
JS = 2/9 * AYS + 2/9 * AYB + 2/9 * TR + 1/9 * HI + 1/9 * EPSD + 1/9 * (CAA/5)

    To realize this requirement, the computeJobScore(settings: comparisonSettings) method was added to the Job class.

## Requirement 7
The user interface must be intuitive and responsive.
    
    This is not represented in my design, as it will be handled entirely within the GUI implementation.

## Requirement 8
For simplicity, you may assume there is a single system running the app (no communication or saving between devices is necessary).

    To realize this requirement, a single JobComparisonApp class was created.