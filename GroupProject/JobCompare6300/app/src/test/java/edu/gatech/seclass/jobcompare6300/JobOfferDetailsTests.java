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

import java.util.List;

@RunWith(RobolectricTestRunner.class)
public class JobOfferDetailsTests {

    private JobOfferDetails activity;
    private RobolectricViewAssertions rva = new RobolectricViewAssertions();
    private JobDatabaseHelper jobDatabaseHelper;

    @Before
    public void setUp() {
        Context context = RuntimeEnvironment.getApplication();
        jobDatabaseHelper = new JobDatabaseHelper(context);

        Intent intent = new Intent(context, JobOfferDetails.class);
        activity = Robolectric.buildActivity(JobOfferDetails.class, intent).create().get();
        activity.setJobDatabaseHelper(jobDatabaseHelper);
        rva.setActivity(activity);
    }

    @Test(timeout = 500)
    public void testJobOfferInvalidInputs() {
        rva.replaceText(R.id.jobTitleInput, "2323");
        rva.replaceText(R.id.companyInput, "2323");
        rva.replaceText(R.id.cityInput, "2323");
        rva.replaceText(R.id.stateInput, "2323");
        rva.replaceText(R.id.costOfLivingInput, "hi there");
        rva.replaceText(R.id.salaryInput, "hi there");
        rva.replaceText(R.id.bonusInput, "hi there");
        rva.replaceText(R.id.tuitionInput, "hi there");
        rva.replaceText(R.id.healthInput, "hi there");
        rva.replaceText(R.id.epsdInput, "hi there");
        rva.replaceText(R.id.adoptionInput, "hi there");

        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);

        rva.assertTextViewError(R.id.jobTitleInput, "Job Title is missing or has wrong text");
        rva.assertTextViewError(R.id.companyInput, "Company is missing or has wrong text");
        rva.assertTextViewError(R.id.cityInput, "City is missing or has wrong text");
        rva.assertTextViewError(R.id.stateInput, "State is missing or has wrong text");
        rva.assertTextViewError(R.id.costOfLivingInput, "Cost of Living is missing or has wrong text");
        rva.assertTextViewError(R.id.salaryInput, "Salary is missing or has wrong text");
        rva.assertTextViewError(R.id.bonusInput, "Bonus is missing or has wrong text");
        rva.assertTextViewError(R.id.tuitionInput, "Tuition is missing or has wrong text");
        rva.assertTextViewError(R.id.healthInput, "Health Insurance is missing or has wrong text");
        rva.assertTextViewError(R.id.epsdInput, "Employee Discount is missing or has wrong text");
        rva.assertTextViewError(R.id.adoptionInput, "Adoption is missing or has wrong text");
    }

    @Test(timeout = 500)
    public void testOfferCreationFirstTime() {
        rva.replaceText(R.id.jobTitleInput, "Software Engineer");
        rva.replaceText(R.id.companyInput, "Google");
        rva.replaceText(R.id.cityInput, "Atlanta");
        rva.replaceText(R.id.stateInput, "GA");
        rva.replaceText(R.id.costOfLivingInput, "100");
        rva.replaceText(R.id.salaryInput, "100000");
        rva.replaceText(R.id.bonusInput, "10000");
        rva.replaceText(R.id.tuitionInput, "5000");
        rva.replaceText(R.id.healthInput, "100");
        rva.replaceText(R.id.epsdInput, "100");
        rva.replaceText(R.id.adoptionInput, "1000");

        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);

        List<Job> jobsList = jobDatabaseHelper.getAllJobs();

        assertEquals(1, jobsList.size());
    }
}
