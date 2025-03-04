package edu.gatech.seclass.jobcompare6300;

import static org.junit.Assert.assertEquals;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.LooperMode;
import org.robolectric.shadows.ShadowLooper;
import org.robolectric.shadows.ShadowToast;
import static org.robolectric.Shadows.shadowOf;

@RunWith(RobolectricTestRunner.class)
@LooperMode(LooperMode.Mode.PAUSED)
public class ComparisonSettingsTest {
    private ComparisonSettings activity;
    private JobDatabaseHelper jobDatabaseHelper;
    private RobolectricViewAssertions rva = new RobolectricViewAssertions();
    private Context context;

    @Before
    public void setUp() {
        context = RuntimeEnvironment.getApplication();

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
        // Reset any previous Toasts
        ShadowToast.reset();
        // Check default weights for all fields (assuming EditText views are set with default values)
        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);
        ShadowLooper.idleMainLooper();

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
        // Reset any previous Toasts
        ShadowToast.reset();

        rva.replaceText(R.id.salaryWeightInput, "10");
        rva.replaceText(R.id.bonusWeightInput, "10");
        rva.replaceText(R.id.tuitionWeightInput, "10");
        rva.replaceText(R.id.healthInsuranceWeightInput, "10");
        rva.replaceText(R.id.employeeDiscountWeightInput, "10");
        rva.replaceText(R.id.adoptionWeightInput, "10");

        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);
        ShadowLooper.idleMainLooper();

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
        // Reset any previous Toasts
        ShadowToast.reset();

        rva.replaceText(R.id.salaryWeightInput, "");
        rva.replaceText(R.id.bonusWeightInput, "");
        rva.replaceText(R.id.tuitionWeightInput, "");
        rva.replaceText(R.id.healthInsuranceWeightInput, "");
        rva.replaceText(R.id.employeeDiscountWeightInput, "");
        rva.replaceText(R.id.adoptionWeightInput, "");

        // Click the save button and check if defaults are applied (assumes validation handles empty cases)
        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);

        // Ensure all queued tasks are executed
        shadowOf(Looper.getMainLooper()).idle();

        // **Check Toast message**
        assertEquals("No changes made. Click cancel to navigate to main menu.", ShadowToast.getTextOfLatestToast());
    }

    // Test when some weights are inputted by user but some are blank
    @Test(timeout = 500)
    public void testSomeWeightsInput() {
        // Reset any previous Toasts
        ShadowToast.reset();

        rva.replaceText(R.id.salaryWeightInput, "5");
        rva.replaceText(R.id.bonusWeightInput, "");
        rva.replaceText(R.id.tuitionWeightInput, "3");

        // Click the save button and check if blanks are handled with defaults
        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);
        ShadowLooper.idleMainLooper();

        rva.assertTextViewError(R.id.bonusWeightInput, "Bonus Weight is missing or is not an integer 0-9");
        rva.assertTextViewError(R.id.healthInsuranceWeightInput, "Health Insurance Weight is missing or is not an integer 0-9");
        rva.assertTextViewError(R.id.employeeDiscountWeightInput, "Employee Discount Weight is missing or is not an integer 0-9");
        rva.assertTextViewError(R.id.adoptionWeightInput, "Adoption Weight is missing or is not an integer 0-9");
    }

    // Test when all valid weights are entered
    @Test(timeout = 500)
    public void testAllValidWeights() {
        // Reset any previous Toasts
        ShadowToast.reset();

        rva.replaceText(R.id.salaryWeightInput, "5");
        rva.replaceText(R.id.bonusWeightInput, "6");
        rva.replaceText(R.id.tuitionWeightInput, "3");
        rva.replaceText(R.id.healthInsuranceWeightInput, "2");
        rva.replaceText(R.id.employeeDiscountWeightInput, "7");
        rva.replaceText(R.id.adoptionWeightInput, "1");

        // Click the save button
        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);
        ShadowLooper.idleMainLooper();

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

