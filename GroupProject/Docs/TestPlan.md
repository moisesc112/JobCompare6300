# Test Plan

*This is the template for your test plan. The parts in italics are concise explanations of what should go in the corresponding sections and should not appear in the final document.*

**Author**: jgreene88

## 1 Testing Strategy

### 1.1 Overall strategy

The first testing strategy we'd like to do is unit testing. The unit tests will be used to test individual functionalities of the app. The unit tests will focus on specific methods called in the MainMenu, Job, and Comparison Settings objects and assert the correctness of them. For example, for unit testing the MainMenu's editCurrentJob(), we'll check if it correctly saves the udpated values given to it. As another example there'll be another unit test for the same method that may check if it throws the appropriate error when given incorrect values (string values for an integer input). The next type of testing that will be performed will be integration testing. This will be used to test how objects interact with other objects in the app. For example, one integration test will call createJobOffer() twice, then compre the two jobs. The test will assert that the comparison worked as expected and that in turn checks if the Jobs were saved correctly and if the comparison settings calcualted the expected score to use for the ranking.

### 1.2 Test Selection

We'll be using White-box testing for this app, specifically we'll be putting a focus on line coverage (also known as statement coverage). Using line coverage allows us to calculate branch coverage to see if all possible facets of the program have been covered. This approach will be used at all levels of the app

### 1.3 Adequacy Criterion

The quality of the unit tests will be dictated by the line coverage. Line coverage of ~90% is our goal. This will be achieved by unit tests that cover all functions that a class or object performs. Integration tests will also be contributory to the line coverage and should capture full scope fo functionality of the app. In short, we'll be using unit tests and integration tests to achieve this line coverage goal.

### 1.4 Bug Tracking

They'll be tracked in our group chat's bug-tracking section where each of us can print the bug encountered.

### 1.5 Technology

Junit and Mockito will be used for testing. Junit will be used to organize test cases and to perform assertEquals(), and other methods. Mockito will be used as placeholders for integration testing just so that the object/method we're actually testing can be tested. For example, compareRankedJob() relies on 2 classes so Mockito can be used for that.

## 2 Test Cases

__________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________

**Test Case Name**-----------------------------------------------------------------------------------------------------**Steps**-----------------------------------------------------------------------------------------------------------------------------------------------------------------**Expected Results**-------------------------------------------------------**Actual Results**--------**Pass/Fail|
__________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________

| testEditCurrentJob()               | 1. Create a Job object to serve as an existing job  2. call editCurrentJob() and edit current Job object 3. See if Job was edited and saved                                                   | editCurrentJob() will have updated the job object                                                                                    | Fill in Later | Fill in Later
| testEditCurrentJobFail()           | 1. Call editCurrentJob() without a current job selected 2. See if editCurrentJob() throws apropriate error                                                                                    | editCurrentJob() will throw appropriate error message                                                                                | Fill in later | Fill in later
| testJobOfferInvalidInputs()        | 1. Call createJobOffer() and give invalid inputs (letters for float values for example) 2. See if Job object throws appripriate error                                                         | createJobOffer() will throw appropriate error messsage                                                                               | Fill in later | Fill in Later
| testJobOfferCreationFirstTime()    | 1. Call createJobOffer() and, after valid inputs are provided, see if creates a Job object that becomes the currentJob                                                                        | creaetJobOffer() will accept input and set currentJob                                                                                | Fill in later | Fill in Later
| testJobOfferCreationNotFirstTime() | 1. Call createJobOffer(), with currentJob not being null, and provide it valid inputs and insert it into the jobOffers list (uses assert() to check for correctness)                          | createJobOffer() will append a new job to the jobOffer list                                                                          | Fill in later | Fill in Later
| testComputeJobScore()              | 1. Call createJobOffer(), provide valid input, then see if Job.computeJobScore() computes after using Mockito to mock ComparisonSettings                                                      | createJobOffer() will generate a score                                                                                               | Fill in later | Fill in Later
| testEditJObOffer()                 | 1. Call editJobOffer() and see if it updates the job passed through it (uses assert() to check for correctness)                                                                               | editJobOffer() will update job selected                                                                                              | Fill in later | Fill in Later
| testEditJobOfferFail()             | 1. Call editJobOffer and see if it throws appropriate message if there's no job select or no current job                                                                                      | editJobOffer() will display appropriate fail message                                                                                 | Fill in later | Fill in Later
| testAdjustComparisonSettings()     | 1. call adjustComparisonSettings and see if it allows the update of its values provided input (verified through assert())                                                                     | adjustComparisonSettings() will update its weights                                                                                   | Fill in later | Fill in Later
| testAdjustComparisonSettingsFail() | 1. Call adjustComparisonSettings and see if it throws the appropriate error message for invalid input (string input for salaryWeight for ex. Use assert to check message)                     | adjustComparisonSettings() will throw appropriate message                                                                            | Fill in later | Fill in Later
| compareRankedJob()                 | 1. Create 2 Mockito job objects 2. Use Mockito to create an adjustComparisonSettings object 3. See if compareRankedJob() ranks job appropriately with the ranking algo                        | compareRankedJOb() should produce the correct ranking                                                                                | Fill in later | Fill in Later
| compareRankedJObFail()             | 1. Don't create 2 job objects nor an adjustComparisonSettings 2. See if compareRankedJob() throws appropriate message (create at least 2 jobs)                                                | compareRankedJob() throws intended message                                                                                           | Fill in later | Fill in Later
| integrationTestRun1()              | 1. Through main menu interface create 2 jobs 2. Adjust comparison settings 3. Edit the current job byu adjusting salary 4. rank the jobs 5. use Assert to check correctness of this test run  | the jobs should be ranked accordingly and have gone through score changes based on adjustments made to a job                         | Fill in later | Fill in Later
| integrationTestRun2()              | 1. Through main menu, run through the same process as the last test run but create 2 more jobs and use assert to check that the table created form the rank appears as it should              | the jobs should be ranked accordingly and the table displayed after ranking should adjust to 4 jobs                                  | Fill in later | Fill in Later
