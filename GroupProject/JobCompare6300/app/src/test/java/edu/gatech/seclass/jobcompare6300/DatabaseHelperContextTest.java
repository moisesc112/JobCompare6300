package edu.gatech.seclass.jobcompare6300;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.LooperMode;

import java.io.File;
import java.util.List;

@RunWith(RobolectricTestRunner.class)
@LooperMode(LooperMode.Mode.PAUSED)
public class DatabaseHelperContextTest {

    private ComparisonSettings activity;
    private JobDatabaseHelper jobDatabaseHelper;
    private static final String DATABASE_NAME = "job_database";
    private SQLiteDatabase db;
    private RobolectricViewAssertions rva = new RobolectricViewAssertions();
    private Context context;

    @Before
    public void setUp() {
        context = RuntimeEnvironment.getApplication();

        // Delete the database to clear any cached data
        context.deleteDatabase(DATABASE_NAME);

        Intent intent = new Intent(context, ComparisonSettings.class);
        activity = Robolectric.buildActivity(ComparisonSettings.class, intent).create().get();
        rva.setActivity(activity);

        jobDatabaseHelper = new JobDatabaseHelper(context);

        db = jobDatabaseHelper.getWritableDatabase();
    }

    @After
    public void tearDown() {
        db.close();
        jobDatabaseHelper.close();

        Context context = RuntimeEnvironment.getApplication();
        File dbFile = context.getDatabasePath(DATABASE_NAME);
        if (dbFile.exists()) {
            dbFile.delete();
        }
    }

    @Test // test that the databse can store the data when going from different activities
    public void testDatabaseContext() {
        // Test JobOfferDetails
        Context context = RuntimeEnvironment.getApplication();
        Intent intent = new Intent(context, JobOfferDetails.class);
        ActivityController<JobOfferDetails> controller = Robolectric.buildActivity(JobOfferDetails.class, intent).create().start().resume().visible();
        JobOfferDetails jobOfferDetailsActivity = controller.get();
        rva.setActivity(jobOfferDetailsActivity);


        Job job1 = new Job();
        job1.setJobTitle("Software Engineer");
        job1.setCompany("Google");
        job1.setCity("Mountain View");
        job1.setState("CA");
        job1.setCostOfLivingIndex(150);
        job1.setSalary(150000.0f);
        job1.setBonus(20000.0f);
        job1.setTuitionReimbursement(5000.0f);
        job1.setHealthInsurance(1000.0f);
        job1.setEmployeeDiscount(500.0f);
        job1.setAdoptionAssistance(2000.0f);

        JobScoreWeights weights = new JobScoreWeights();
        weights.setId("1");
        weights.setSalaryWeight(4);
        weights.setBonusWeight(3);
        weights.setTuitionWeight(2);
        weights.setHealthInsuranceWeight(1);
        weights.setEmployeeDiscountWeight(1);
        weights.setAdoptionWeight(1);

        rva.replaceText(R.id.jobTitleInput, "Software Engineer");
        rva.replaceText(R.id.companyInput, "Google");
        rva.replaceText(R.id.cityInput, "Mountain View");
        rva.replaceText(R.id.stateInput, "CA");
        rva.replaceText(R.id.costOfLivingInput, "150");
        rva.replaceText(R.id.salaryInput, "150000");
        rva.replaceText(R.id.bonusInput, "20000");
        rva.replaceText(R.id.tuitionInput, "5000");
        rva.replaceText(R.id.healthInput, "1000");
        rva.replaceText(R.id.epsdInput, "500");
        rva.replaceText(R.id.adoptionInput, "2000");

        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);

        controller.pause().stop().destroy();


        // Test ComparisonSettings
        Intent comparisonIntent = new Intent(context, ComparisonSettings.class);
        ActivityController<ComparisonSettings> comparisonController = Robolectric.buildActivity(ComparisonSettings.class, comparisonIntent).create().start().resume().visible();
        ComparisonSettings comparisonSettingsActivity = comparisonController.get();
        rva.setActivity(comparisonSettingsActivity);

        rva.replaceText(R.id.salaryWeightInput, "4");
        rva.replaceText(R.id.bonusWeightInput, "3");
        rva.replaceText(R.id.tuitionWeightInput, "2");
        rva.replaceText(R.id.healthInsuranceWeightInput, "1");
        rva.replaceText(R.id.employeeDiscountWeightInput, "1");
        rva.replaceText(R.id.adoptionWeightInput, "1");

        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);

        comparisonController.pause().stop().destroy();

        // Test getAllJobs and getWeights
        List<Job> jobList = jobDatabaseHelper.getAllJobs();
        JobScoreWeights retrievedWeights = jobDatabaseHelper.getWeights();

        // Assertions for Jobs

        assertEquals(1, jobList.size());

        Job addedJob = jobList.get(0);

        assertTrue(job1.equals(addedJob));
        assertTrue(weights.equals(retrievedWeights));
    }
}
