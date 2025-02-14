1. **When the app is started, the user is presented with the main menu, which allows the user to (1) enter or edit current job details, (2) enter job offers, (3) adjust the comparison settings, or (4) compare job offers (disabled if no job offers were entered yet[^1]).**  

	  
To realize this requirement, a Main Menu class was created as the entry point, with 4 operations: 	  
‘enterJobDetails()’, ‘enterJobOffers()’, ‘adjustComparisonSettings()’, and ‘compareJobs()’. To ensure that ‘compareJobs()’ is disabled if no job offers have been entered yet, 
I added a Boolean ‘hasOffersEntered’ to keep track of whether there are any job offers entered. This Boolean has a default value of ‘false’ until the user saves a Job Offer. 

2. **When choosing to *enter current job details,* a user will:**  
   1. **Be shown a user interface to enter (if it is the first time) or edit all the details of their current job, which consists of:**  
      1. **Title**  
      2. **Company**  
      3. **Location (entered as city and state)**  
      4. **Cost of living in the location (expressed as an index)**  
      5. **Yearly salary**   
      6. **Yearly bonus**   
      7. **Tuition Reimbursement ($0 to $15000 inclusive annually)**  
      8. **Health Insurance ($0-$1000 inclusive \+ 2% of AYS annually)**  
      9. **Employee Product/Service Discount (dollar amount up to 18% of Yearly Salary)**   
      10. **Child Adoption Assistance (expressed as a lump sum $0 to $30000 inclusive available over 5 years)**  
   2. **Be able to either save the job details or cancel and exit without saving, returning in both cases to the main menu.**

To realize this requirement, the operation ‘enterJobDetails()’ in ‘MainMenu’ will allow the user to enter (if it is the first time) all the details of their current job. If it is not the first time, 
the user will have the option in the ‘CurrentJob’ class to use the ‘editJobDetails()’ operation. With this operation, the user will be able to edit all the details of their current job. 
The ‘CurrentJob’ class contains  ‘saveJobAndReturn()’ which will allow the user to save the job details and return to the main menu. The ‘CurrentJob’ class also contains the ‘cancelJobAndReturn() operation, 
which will allow the user to exit without saving, thus returning to the main menu.  

The ‘CurrentJob’ class inherits from the ‘Job’ class. This inheritance passes all the details of the job: such as a String ‘title’ to represent the title of the job. A String ‘Company’ to represent the company of the job. 
A String ‘location’ to represent the city and state of the job. A Integer ‘costOfLivingIndex’ to represent the cost of living as an index. A Money ‘yearlySalary’ to represent the yearly salary in terms of currency using the utility class ‘Money’. 
A Money ‘yearlyBonus’ to represent the yearly bonus in terms of currency. A Money ‘tuitionReimbursement’ to represent the Tuition Reimbursement in terms of currency. A Money ‘healthInsurance’ to represent the Health Insurance in terms of currency. 
A Money ‘employeeDiscount’ to represent the Employee Product/Service Discount in terms of currency. A Money ‘childAdoptionAssistance’ to represent the Child Adoption Assistance in terms of currency. 

3. **When choosing to *enter job offers,* a user will:**  
   1. **Be shown a user interface to enter all the details of the offer, which are the same ones listed above for the current job.**  
   2. **Be able to either save the job offer details or cancel.**  
   3. **Be able to (1) enter another offer, (2) return to the main menu, or (3) compare the offer (if they saved it) with the current job details (if present).**

To realize this requirement, the operation ‘enterJobOffers()’ in ‘MainMenu’ will allow the user to enter all the details of the Job Offer, which are the same details used in the ‘CurrentJob’ class, as the ‘JobOffer’ class also inherits from the ‘Job’ class. 
Thus, each of the details, ‘title’, ‘company’, ‘location’, ‘costOfLivingIndex’, ‘yearlySalary’, ‘yearlyBonus’, ‘tuitionReimbursement’, ‘healthInsurance’, ‘employeeDiscount’, and ‘childAdoptionAssistance’ are of the same type and serve the same purpose as described 
in the justification of Requirement 2\. 

The ‘JobOffer’ class also contains the ‘saveJobOffer()’ operation which will allow the user to save the job offer details. The class also contains the ‘cancelJobOffer()’ operation which will allow the user to cancel the job offer details. 
The class also contains the ‘returnToMenu()’ operation which will allow the user to return to the main menu. The class also contains the ‘enterJobOffer()’ operation which will allow the user to enter another job offer. 
The class contains the ‘compareCurrentJob(currentJob, jobOffer)’ operation, which will allow the user to compare the current job (if present)  to the job offer entered (if saved) only if the Boolean ‘hasSavedOffer’ is true (has default value of false), 
and if the currentJob is not null. The ‘JobOffer’ class also uses the ‘JobScoreCalculator’ class in order to calculate the ‘jobScore’ to be used in the comparison between the ‘currentJob’ and ‘jobOffer’.

4. **When *adjusting the comparison settings,* the user can assign integer *weights* to:**  
   1. **Yearly salary**  
   2. **Yearly bonus**  
   3. **Tuition Reimbursement**  
   4. **Health Insurance**  
   5. **Employee Product/Service Discount**  
   6. **Child Adoption Assistance**

   **NOTE: These factors should be integer-based from 0 (no interest/don’t care) to 9 (highest interest). Default value for all weights: 1**

- **If no weights are assigned, all factors are considered equal.**  
- **The user must be able to either save the comparison settings or cancel both will return the user to the main menu.**

To realize this requirement, the operation ‘adjustComparisonSettings()’ in ‘MainMenu’ will allow the user to assign integer weights to all the details in the ‘ComparisonSettings’ class. By default, these integers are all assigned a value of 1\. 
The integer details assigned are the following: ‘yearlySalaryWeight’ to represent the Yearly salary, ‘yearlyBonusWeight’ to represent the Yearly bonus, ‘tuitionReimbursementWeight’ to represent the Tuition Reimbursement, ‘healthInsuranceWeight’ 
to represent the Health Insurance, ‘employeeDiscountWeight’ to represent the Employee Product/Service Discount, and ‘childAdoptionAssistanceWeight’ to represent the Child Adoption Assistance. 

In addition, the ‘ComparisonSettings’ class also has the ‘saveSettingsAndReturn()’ operation which will save the comparison settings and return the user to the main menu. The class also has the ‘cancelSettingsAndReturn()’ operation which will cancel 
the current settings and return the user to the main menu. 

5. **When choosing to *compare job offers,* a user will:**  
   1. **Be shown a list of job offers, displayed as Title and Company, ranked from best to worst (see below for details), and including the current job (if present), clearly indicated.**  
   2. **Select two jobs to compare and trigger the comparison.**  
   3. **Be shown a table comparing the two jobs, displaying, for each job:**  
      1. **Title**  
      2. **Company**  
      3. **Location**   
      4. **Yearly salary adjusted for cost of living**  
      5. **Yearly bonus adjusted for cost of living**  
      6. **Tuition Reimbursement (TR)**  
      7. **Health Insurance (HI) **   
      8. **Employee Product/Service Discount (EPSD)**  
      9. **Child Adoption Assistance (CAA)**  
      10. **Job Score \- (JS) Calculation shown in Requirement \#6**  
   4. **Be offered to perform another comparison or go back to the main menu.**

To realize this requirement, the operation ‘compareJobs()’ in ‘MainMenu’ will allow the user to access the ‘CompareJobManager’ class. In this class, the ‘rankJobs(listOfJobs)’ operation will be performed utilizing the ‘JobScoreCalculator’ class to calculate the ‘jobScore’, 
and then the list of job offers will be ranked from best to worst, including the current job if present as denoted from the attribute ‘listOfJobs’ which contains a list of all the currently saved Jobs. The class will also have the ‘compareJobOffers(JobOffer1, JobOffer2)’ 
operation to be able to compare two jobs, displaying for each their details, as well as their Job Score calculated in the ‘JobScoreCalculator’ class.  This class will also have a ‘returnToMainMenu()’ operation allowing the user to return back to the main menu, 
or they could use the ‘compareJobOffers(JobOffer1, JobOffer2)’ operation again to perform another comparison. 

6. **When ranking jobs, a job’s score is computed as the weighted average of:**

   **JS \= AYS \+ AYB \+ TR \+ HI \+ EPSD \+ (CAA/5)**  
   **where:**  
   **AYS \= Yearly Salary Adjusted for cost of living**  
   **AYB \= Yearly Bonus Adjusted for cost of living**  
   **TR \= Tuition Reimbursement ($0 to $15000 inclusive annually)**  
   **HI \= Health Insurance ($0-$1000 inclusive \+ 2% of AYS annually)**  
   **EPSD \= Employee Product/Service Discount (dollar amount up to 18% of Yearly Salary)**  
   **CAA \= Child Adoption Assistance (expressed as a lump sum available over 5 years)**  
     
     
     
   **For example, if the weights are 2 for the yearly salary, 2 for the yearly bonus, 2 for Tuition Reimbursement, and 1 for all other factors, the score would be computed as:**

**JS \= 2/9 \* AYS \+ 2/9 \* AYB \+ 2/9 \* TR \+ 1/9 \* HI \+ 1/9 \* EPSD \+ 1/9 \* (CAA/5)** 

To realize this requirement, the class ‘JobScoreCalcualtor’ uses the ‘calculateJobScore(Job)’ operation to calculate the job score for the selected Job when called from either the ‘JobOffer’ class or the ‘CompareJobManager’ class. 
The ‘calculateJobScore(Job)’ operation uses the equation above, and uses the weights from the ‘ComparisonSettings’ class to compute the job score. 

7. **The user interface must be intuitive and responsive.**

	This is not represented in my design, as my design handles the data, not the UI, which is handled by the GUI implementation. 

8. **For simplicity, you may assume there is a *single system* running the app (no communication or saving between devices is necessary)**

	To realize this requirement, there is a single entry point in the ‘MainMenu’ class, with no connections to other devices for either communication or saving. 

[^1]: 