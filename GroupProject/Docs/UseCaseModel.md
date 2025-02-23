# Use Case Model

*This is a use case model for Job Offer Comparison App.

**Author**: Sangita Pattanaik/Team134

## 1 Use Case Diagram

![UseCaseDiagram.png](UseCaseDiagram.png)

## 2 Use Case Descriptions

####Use case : Enter Current Job Details
*Requirement: This use case allows the user to enter details of their current job.
*Pre-Conditions: The save, edit and cancel options must be available.
*Post-conditions:  After executing this use case, the user must have saved the job details or canceled without saving, returning to the main menu in both cases.
*Scenarios: The user enters their current job details for the first time, edit existing details, or cancel without saving and return to the main menu.

##### Use Case : Enter Job Offers
 
*Requirement: This use case allows user to enter the job offer details.
*Pre-Conditions: The options to save, Comparison Job Offers and cancel must be available. 
*Post-conditions:  After executing this use case, the user is able to save the job details or cancel without saving or enter another offer or  compare the saved offer with the current job details (if available).
*Scenarios: The user enters job offer details and either saves and returns to the main menu, enter multiple offers, proceed to compare offers, or cancel without saving and return to the main menu.

##### Use Case : Adjust Comparison settings
 
*Requirement: This use case enables the user to assign weights to various job details.
*Pre-Conditions: Each factor has a default value of 1.
*Post-conditions: User is able to assign integer weights ranging from 0 to 9. If no weights are assigned, all factors are treated equally.
*Scenarios: The user assigns integer weights to specific job factors. They can either save the changes and return to the main menu or cancel and return to the main menu without saving.


##### Use Case : Compare Job Offers
 
*Requirement: this use case allows the user to compare the job offers from a list of available offers.
*Pre-Conditions: The user must have at least two job offers or at least one job offer if current job details are available.
*Post-conditions: After running this use case, the user will see a detailed comparison of the selected job offers. Additionally, the user is able to:
1 Enter another job offer, or
2 Return to the main menu
*Scenarios: When user selects Compare Job offer 1. List of job offers appears with descending order based on rankings. 2. User can select two jobs comparison 3.  A table appears on the screen showing the comparison details for selected jobs 4. The user can choose to compare another set of job offers or return to the main menu.


##### Use Case: Save Job Details

*Requirement: This use case allows the user to save details of the current job or any job offer.
*Pre-Conditions: User must have enter the job details 
*Post-conditions: After executing this use case, the user will be able to save any job details.
*Scenarios: When the user selects the option to save job details, all entered information is stored for both the current job and any job offers.


##### Use Case: Cancel Job Details

*Requirement: This use case allows the user to discard the entered details for the current job or a job offer.
*Pre-Conditions: The user must have the option to cancel.
*Post-conditions: After executing this use case, the user is able to discard job details and any changes or edits will not be saved
*Scenarios: When the user selects the cancel option, any modified or entered information is discarded for both the current job and any job offers.
