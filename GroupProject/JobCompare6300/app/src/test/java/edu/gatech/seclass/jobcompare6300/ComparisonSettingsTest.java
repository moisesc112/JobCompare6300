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

        // Delete database to clear previous data
        context.deleteDatabase("job_database");

        Intent intent = new Intent(context, ComparisonSettings.class);
        activity = Robolectric.buildActivity(ComparisonSettings.class, intent).create().get();
        rva.setActivity(activity);

        jobDatabaseHelper = new JobDatabaseHelper(context);
    }

    // ✅ Test valid input scenario for adjusting comparison settings
    @Test(timeout = 1000)
    public void testAdjustComparisonSettings() {
        // Reset any previous toasts
        ShadowToast.reset();

        // Enter valid weight values
        rva.replaceText(R.id.salaryWeightInput, "5");
        rva.replaceText(R.id.bonusWeightInput, "6");
        rva.replaceText(R.id.tuitionWeightInput, "3");
        rva.replaceText(R.id.healthInsuranceWeightInput, "2");
        rva.replaceText(R.id.employeeDiscountWeightInput, "7");
        rva.replaceText(R.id.adoptionWeightInput, "1");

        // Click save
        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);
        ShadowLooper.idleMainLooper();

        // Retrieve saved values from the database
        JobScoreWeights savedWeights = jobDatabaseHelper.getWeights();

        // Validate saved values
        assertEquals(5, savedWeights.getSalaryWeight());
        assertEquals(6, savedWeights.getBonusWeight());
        assertEquals(3, savedWeights.getTuitionWeight());
        assertEquals(2, savedWeights.getHealthInsuranceWeight());
        assertEquals(7, savedWeights.getEmployeeDiscountWeight());
        assertEquals(1, savedWeights.getAdoptionWeight());
    }

    // ✅ Test invalid inputs (empty values, string values)
    @Test(timeout = 1000)
    public void testAdjustComparisonSettingsFail() {
        // Reset any previous toasts
        ShadowToast.reset();

        // Test empty inputs
        rva.replaceText(R.id.salaryWeightInput, "");
        rva.replaceText(R.id.bonusWeightInput, "");
        rva.replaceText(R.id.tuitionWeightInput, "");
        rva.replaceText(R.id.healthInsuranceWeightInput, "");
        rva.replaceText(R.id.employeeDiscountWeightInput, "");
        rva.replaceText(R.id.adoptionWeightInput, "");

        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);
        shadowOf(Looper.getMainLooper()).idle();

        // Check toast message for invalid input
        assertEquals("No changes made. Click cancel to navigate to main menu.", ShadowToast.getTextOfLatestToast());

        // Test string input for numeric fields
        rva.replaceText(R.id.salaryWeightInput, "abc");
        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);
        ShadowLooper.idleMainLooper();

        // Check error messages
        rva.assertTextViewError(R.id.salaryWeightInput, "Salary Weight is missing or is not an integer 0-9");
    }

    // ✅ Test out-of-range values (less than 1, greater than 9)
    @Test(timeout = 1000)
    public void testAdjustComparisonSettingsErr() {
        // Reset any previous toasts
        ShadowToast.reset();

        // Test inputs greater than 9
        rva.replaceText(R.id.salaryWeightInput, "10");
        rva.replaceText(R.id.bonusWeightInput, "10");
        rva.replaceText(R.id.tuitionWeightInput, "10");
        rva.replaceText(R.id.healthInsuranceWeightInput, "10");
        rva.replaceText(R.id.employeeDiscountWeightInput, "10");
        rva.replaceText(R.id.adoptionWeightInput, "10");

        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);
        ShadowLooper.idleMainLooper();

        // Validate error messages for each invalid input
        rva.assertTextViewError(R.id.salaryWeightInput, "Salary Weight is missing or is not an integer 0-9");
        rva.assertTextViewError(R.id.bonusWeightInput, "Bonus Weight is missing or is not an integer 0-9");
        rva.assertTextViewError(R.id.tuitionWeightInput, "Tuition Weight is missing or is not an integer 0-9");
        rva.assertTextViewError(R.id.healthInsuranceWeightInput, "Health Insurance Weight is missing or is not an integer 0-9");
        rva.assertTextViewError(R.id.employeeDiscountWeightInput, "Employee Discount Weight is missing or is not an integer 0-9");
        rva.assertTextViewError(R.id.adoptionWeightInput, "Adoption Weight is missing or is not an integer 0-9");

        // Test inputs less than 1
        rva.replaceText(R.id.salaryWeightInput, "-1");
        rva.replaceText(R.id.bonusWeightInput, "0");

        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);
        ShadowLooper.idleMainLooper();

        // Validate error messages for out-of-range values
        rva.assertTextViewError(R.id.salaryWeightInput, "Salary Weight is missing or is not an integer 0-9");
        rva.assertTextViewError(R.id.bonusWeightInput, "Bonus Weight is missing or is not an integer 0-9");
    }
}