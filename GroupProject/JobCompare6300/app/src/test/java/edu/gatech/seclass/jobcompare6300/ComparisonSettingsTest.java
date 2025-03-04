package edu.gatech.seclass.jobcompare6300;

import static org.junit.Assert.assertEquals;

import android.content.Context;
import android.content.Intent;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;

@RunWith(RobolectricTestRunner.class)
public class ComparisonSettingsTest {
    private ComparisonSettings activity;
    private JobDatabaseHelper jobDatabaseHelper;
    private RobolectricViewAssertions rva = new RobolectricViewAssertions();

    @Before
    public void setUp() {
        Context context = RuntimeEnvironment.getApplication();

        // Delete the database to clear any cached data
        context.deleteDatabase("job_database");

        Intent intent = new Intent(context, ComparisonSettings.class);
        activity = Robolectric.buildActivity(ComparisonSettings.class, intent).create().get();
        rva.setActivity(activity);

        jobDatabaseHelper = new JobDatabaseHelper(context);
    }

    // Test the default weights for all variables
    @Test(timeout = 1000)
    public void testDefaultWeights() {
        // Check default weights for all fields (assuming EditText views are set with default values)
        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);

        // Fetch the default weights from the database
        JobScoreWeights defaultWeights = jobDatabaseHelper.getWeights();

        // Assert that the default weights are all 1
        assertEquals(1, defaultWeights.getSalaryWeight());
        assertEquals(1, defaultWeights.getBonusWeight());
        assertEquals(1, defaultWeights.getTuitionWeight());
        assertEquals(1, defaultWeights.getHealthInsuranceWeight());
        assertEquals(1, defaultWeights.getEmployeeDiscountWeight());
        assertEquals(1, defaultWeights.getAdoptionWeight());
    }

    // Test when weight input is more than 9
    @Test(timeout = 500)
    public void testInvalidWeightMoreThanNine() {
        rva.replaceText(R.id.salaryWeightInput, "10");
        rva.replaceText(R.id.bonusWeightInput, "10");
        rva.replaceText(R.id.tuitionWeightInput, "10");
        rva.replaceText(R.id.healthInsuranceWeightInput, "10");
        rva.replaceText(R.id.employeeDiscountWeightInput, "10");
        rva.replaceText(R.id.adoptionWeightInput, "10");

        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);

        rva.assertTextViewError(R.id.salaryWeightInput, "Salary Weight is missing or is not an integer 0-9");
        rva.assertTextViewError(R.id.bonusWeightInput, "Bonus Weight is missing or is not an integer 0-9");
        rva.assertTextViewError(R.id.tuitionWeightInput, "Tuition Weight is missing or is not an integer 0-9");
        rva.assertTextViewError(R.id.healthInsuranceWeightInput, "Health Insurance Weight is missing or is not an integer 0-9");
        rva.assertTextViewError(R.id.employeeDiscountWeightInput, "Employee Discount Weight is missing or is not an integer 0-9");
        rva.assertTextViewError(R.id.adoptionWeightInput, "Adoption Weight is missing or is not an integer 0-9");
    }

    // Test when no weights are inputted
    @Test(timeout = 500)
    public void testNoWeightsInput() {
        rva.replaceText(R.id.salaryWeightInput, "");
        rva.replaceText(R.id.bonusWeightInput, "");
        rva.replaceText(R.id.tuitionWeightInput, "");
        rva.replaceText(R.id.healthInsuranceWeightInput, "");
        rva.replaceText(R.id.employeeDiscountWeightInput, "");
        rva.replaceText(R.id.adoptionWeightInput, "");

        // Click the save button and check if defaults are applied (assumes validation handles empty cases)
        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);

        rva.assertTextViewError(R.id.savebutton, "No changes made. Click cancel to navigate to main menu.");
    }

    // Test when some weights are inputted by user but some are blank
    @Test(timeout = 500)
    public void testSomeWeightsInput() {
        rva.replaceText(R.id.salaryWeightInput, "5");
        rva.replaceText(R.id.bonusWeightInput, "");
        rva.replaceText(R.id.tuitionWeightInput, "3");

        // Click the save button and check if blanks are handled with defaults
        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);

        rva.assertTextViewError(R.id.bonusWeightInput, "Bonus Weight is missing or is not an integer 0-9");
        rva.assertTextViewError(R.id.healthInsuranceWeightInput, "Health Insurance Weight is missing or is not an integer 0-9");
        rva.assertTextViewError(R.id.employeeDiscountWeightInput, "Employee Discount Weight is missing or is not an integer 0-9");
        rva.assertTextViewError(R.id.adoptionWeightInput, "Adoption Weight is missing or is not an integer 0-9");
    }

    // Test when all valid weights are entered
    @Test(timeout = 500)
    public void testAllValidWeights() {
        rva.replaceText(R.id.salaryWeightInput, "5");
        rva.replaceText(R.id.bonusWeightInput, "6");
        rva.replaceText(R.id.tuitionWeightInput, "3");
        rva.replaceText(R.id.healthInsuranceWeightInput, "2");
        rva.replaceText(R.id.employeeDiscountWeightInput, "7");
        rva.replaceText(R.id.adoptionWeightInput, "1");

        // Click the save button
        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);

        // Assert that the values are correctly saved
        // Fetch the saved weights from the database
        JobScoreWeights savedWeights = jobDatabaseHelper.getWeights();

        // Verify that the saved weights match the entered values
        assertEquals(5, savedWeights.getSalaryWeight());
        assertEquals(6, savedWeights.getBonusWeight());
        assertEquals(3, savedWeights.getTuitionWeight());
        assertEquals(2, savedWeights.getHealthInsuranceWeight());
        assertEquals(7, savedWeights.getEmployeeDiscountWeight());
        assertEquals(1, savedWeights.getAdoptionWeight());

    }
}

