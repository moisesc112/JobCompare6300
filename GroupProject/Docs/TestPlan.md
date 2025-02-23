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

![TestPlanTable.png](TestPlanTable.png)