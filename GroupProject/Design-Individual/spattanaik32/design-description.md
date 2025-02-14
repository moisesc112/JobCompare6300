          **D****esign-Description**

  

1.  When the app is started, the user is presented with the main menu, which allows the user to (1) enter or edit current job details, (2) enter job offers, (3) adjust the comparison settings, or (4) compare job offers (disabled if no job offers were entered yet).  

*   In the UserMenu class I have added the details for entry point. Since UserMenu provides options to enter job details, compare jobs, and adjust settings, it is associated with the appropriate classes.

2.  When choosing to _enter current job details,_ a user will:

1.  Be shown a user interface to enter (if it is the first time) or edit all the details of their current job, which consists of:

1.  Title
2.  Company
3.  Location (entered as city and state)
4.  Cost of living in the location (expressed as an [index](https://www.expatistan.com/cost-of-living/index/north-america))
5.  Yearly salary 
6.  Yearly bonus 
7.  Tuition Reimbursement ($0 to $15000 inclusive annually)
8.  Health Insurance ($0-$1000 inclusive + 2% of AYS annually)
9.  Employee Product/Service Discount (dollar amount up to 18% of Yearly Salary) 
10.  Child Adoption Assistance (expressed as a lump sum $0 to $30000 inclusive available over 5 years)

3.  Be able to either save the job details or cancel and exit without saving, returning in both cases to the main menu.

*   For this requirement JobDetails class is created. All the attributes are kept private. HeathInsurance and EmpProdSrvDisc helper class created to have the proper calculation. CurrentJob class is inherited class from JobDetails.  In order to return to UserMenu from other class a simple class ReturnToMenu created to handle the operation.

3.  When choosing to _enter job offers,_ a user will:

1.  Be shown a user interface to enter all the details of the offer, which are the same ones listed above for the current job.
2.  Be able to either save the job offer details or cancel.
3.  Be able to (1) enter another offer, (2) return to the main menu, or (3) compare the offer (if they saved it) with the current job details (if present).

*   JobOffer class is inherited from JobDetails class.  In JobOffer class I have added methods saveOffer(), addAnotherJob(), compareJob() to execute requirement 3.3

4.  When _adjusting the comparison settings,_ the user can assign integer _weights_ to:

1.  Yearly salary
2.  Yearly bonus
3.  Tuition Reimbursement
4.  Health Insurance
5.  Employee Product/Service Discount
6.  Child Adoption Assistance

NOTE: These factors should be integer-based from 0 (no interest/don’t care) to 9 (highest interest). Default value for all weights: 1

*   If no weights are assigned, all factors are considered equal.
*   The user must be able to either save the comparison settings or cancel both will return the user to the main menu.
*   For point 4 requirement, I have created ComparisonAdjustment class.  The attributes are marked as private and type as int.It has adjWeights methods for assigning the value. To return to main menu this class connects with ReturnToMenu class. Also ComparisonAdjustment connects to JobScore class and provides weights for score calculation. ComparisonAdjustment provides weights that are used by all instances of JobScore. This means one instance of ComparisonAdjustment can be associated with multiple JobScore instances.So the JobScore side would have 0..\* (because a job score may exist without weights if not yet adjusted).

5.  When choosing to _compare job offers,_ a user will:

1.  Be shown a list of job offers, displayed as Title and Company, ranked from best to worst (see below for details), and including the current job (if present), clearly indicated.
2.  Select two jobs to compare and trigger the comparison.
3.  Be shown a table comparing the two jobs, displaying, for each job:

1.  Title
2.  Company
3.  Location 
4.  Yearly salary adjusted for cost of living
5.  Yearly bonus adjusted for cost of living
6.  Tuition Reimbursement (TR)
7.  Health Insurance (HI)  
8.  Employee Product/Service Discount (EPSD)
9.  Child Adoption Assistance (CAA)
10.  Job Score - (JS) Calculation shown in Requirement #6

5.  Be offered to perform another comparison or go back to the main menu.

*   For this requirement I have added CompareOffers class. This class take details from JobDetails and JobScore and calls methods showJobs() and displayCompTable() to execute two jobs comparison and display table with all the JobDetails attributes. Since CompareOffers interacts with multiple JobDetails objects (e.g., when comparing job offers), this association includes a multiplicity of 1..\* on the JobDetails side.

  

6.  When ranking jobs, a job’s score is computed as the **weighted** average of:  
      
    

JS = AYS + AYB + TR + HI + EPSD + (CAA/5)  
where:  
AYS = Yearly Salary Adjusted for cost of living  
AYB = Yearly Bonus Adjusted for cost of living  
TR = Tuition Reimbursement ($0 to $15000 inclusive annually)

HI = Health Insurance ($0-$1000 inclusive + 2% of AYS annually)

EPSD = Employee Product/Service Discount (dollar amount up to 18% of Yearly Salary)

CAA = Child Adoption Assistance (expressed as a lump sum available over 5 years)

  

  

  

For example, if the weights are 2 for the yearly salary, 2 for the yearly bonus, 2 for Tuition Reimbursement, and 1 for all other factors, the score would be computed as:  

JS = 2/9 \* AYS + 2/9 \* AYB + 2/9 \* TR + 1/9 \* HI + 1/9 \* EPSD + 1/9 \* (CAA/5) 

  

*   For this requirement JobScore class is created. It connects with JobDetails class and subclass YearlySalAdj and YearlyBonusAdj to calculate the score.

7.  The user interface must be intuitive and responsive.
8.  For simplicity, you may assume there is a _single system_ running the app (no communication or saving between devices is necessary).

Note 1:  To be precise, this functionality will be enabled if there are either (1) at least two job offers, in case there is no current job, or (2) at least one job offer, in case there is a current job.

*   Point 7 and point 8  and Note 1:requirements are not shown in UML diagram. They will be taken care during application /GUI  development.