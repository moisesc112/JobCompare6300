package edu.gatech.seclass.jobcompare6300;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;

import androidx.recyclerview.widget.RecyclerView;
import androidx.test.ext.junit.rules.ActivityScenarioRule;

import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.LooperMode;
import org.robolectric.shadows.ShadowLooper;
import org.robolectric.shadows.ShadowToast;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

@RunWith(RobolectricTestRunner.class)
@LooperMode(LooperMode.Mode.PAUSED)
public class DatabaseHelperContextTest {

    private ComparisonSettings activity;
    private JobDatabaseHelper jobDatabaseHelper;
    private JobScoreWeights jobScoreWeights;
    private static final String DATABASE_NAME = "job_database";
    private SQLiteDatabase db;
    private RobolectricViewAssertions rva = new RobolectricViewAssertions();
    private Context context;

    @Rule
    public ActivityScenarioRule<CompareJobOffer> activityRule =
            new ActivityScenarioRule<>(CompareJobOffer.class);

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

    @Test
    public void testCurrentJobOfferStored() throws InterruptedException {
        ShadowToast.reset();
        CountDownLatch latch = new CountDownLatch(1);

        Context context = RuntimeEnvironment.getApplication();
        Intent intent = new Intent(context, CurrentJobDetails.class);
        ActivityController<CurrentJobDetails> controller = Robolectric.buildActivity(CurrentJobDetails.class, intent).create().start().resume().visible();
        CurrentJobDetails CurrentJobDetailsActivity = controller.get();
        rva.setActivity(CurrentJobDetailsActivity);

        String jobTitle = "Software Engineer";
        String company = "Google";
        String city = "Atlanta";
        String state = "GA";
        String costOfLiving = "9";
        String salary = "100000";
        String bonus = "10000";
        String tuition = "5000";
        String health = "1000";
        String epsd = "500";
        String adoption = "2000";

        Job job1 = new Job();
        job1.setJobTitle(jobTitle);
        job1.setCompany(company);
        job1.setCity(city);
        job1.setState(state);
        job1.setCostOfLivingIndex(Integer.parseInt(costOfLiving));
        job1.setSalary(Float.parseFloat(salary));
        job1.setBonus(Float.parseFloat(bonus));
        job1.setTuitionReimbursement(Float.parseFloat(tuition));
        job1.setHealthInsurance(Float.parseFloat(health));
        job1.setEmployeeDiscount(Float.parseFloat(epsd));
        job1.setAdoptionAssistance(Float.parseFloat(adoption));
        job1.setCurrentJob(1);

        rva.replaceText(R.id.curJobTitleInput, jobTitle);
        rva.replaceText(R.id.curCompanyInput, company);
        rva.replaceText(R.id.curCityInput, city);
        rva.replaceText(R.id.curStateInput, state);
        rva.replaceText(R.id.curCostOfLivingInput, costOfLiving);
        rva.replaceText(R.id.curSalaryInput, salary);
        rva.replaceText(R.id.curBonusInput, bonus);
        rva.replaceText(R.id.curTuitionInput, tuition);
        rva.replaceText(R.id.curHealthInput, health);
        rva.replaceText(R.id.curEpsdInput, epsd);
        rva.replaceText(R.id.curAdoptionInput, adoption);

        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);

        ShadowLooper.idleMainLooper();
        latch.await(5, TimeUnit.SECONDS);

        List<Job> jobList = jobDatabaseHelper.getAllJobs();
        assertEquals(1, jobList.size());
        assertTrue(job1.equals(jobList.get(0)));

        // destroy activity
        controller.pause().stop().destroy();
    }

    @Test
    public void testUpdateCurrentJob() throws InterruptedException {

        ShadowToast.reset();

        CountDownLatch latch = new CountDownLatch(1);

        Job job1 = new Job();
        job1.setJobTitle("Software Engineer");
        job1.setCompany("Google");
        job1.setCity("Mountain View");
        job1.setState("CA");
        job1.setCostOfLivingIndex(9);
        job1.setSalary(150000.0f);
        job1.setBonus(20000.0f);
        job1.setTuitionReimbursement(5000.0f);
        job1.setHealthInsurance(1000.0f);
        job1.setEmployeeDiscount(500.0f);
        job1.setAdoptionAssistance(2000.0f);
        job1.setCurrentJob(1);

        // pre-load a current job
        jobDatabaseHelper.addJob(job1);

        ShadowLooper.idleMainLooper();

        // reset the activity
        Context context = RuntimeEnvironment.getApplication();
        Intent intent = new Intent(context, CurrentJobDetails.class);
        ActivityController<CurrentJobDetails> controller = Robolectric.buildActivity(CurrentJobDetails.class, intent).create().start().resume().visible();
        CurrentJobDetails CurrentJobDetailsActivity = controller.get();
        rva.setActivity(CurrentJobDetailsActivity);

        ShadowLooper.idleMainLooper();
        latch.await(5, TimeUnit.SECONDS);

        rva.assertTextViewText(R.id.curJobTitleInput, job1.getJobTitle());
        rva.assertTextViewText(R.id.curCompanyInput, job1.getCompany());
        rva.assertTextViewText(R.id.curCityInput, job1.getCity());
        rva.assertTextViewText(R.id.curStateInput, job1.getState());
        rva.assertTextViewText(R.id.curCostOfLivingInput, String.valueOf(job1.getCostOfLivingIndex()));
        rva.assertTextViewText(R.id.curSalaryInput, String.valueOf(job1.getSalary()));
        rva.assertTextViewText(R.id.curBonusInput, String.valueOf(job1.getBonus()));
        rva.assertTextViewText(R.id.curTuitionInput, String.valueOf(job1.getTuitionReimbursement()));
        rva.assertTextViewText(R.id.curHealthInput, String.valueOf(job1.getHealthInsurance()));
        rva.assertTextViewText(R.id.curEpsdInput, String.valueOf(job1.getEmployeeDiscount()));
        rva.assertTextViewText(R.id.curAdoptionInput, String.valueOf(job1.getAdoptionAssistance()));

        Job job2 = new Job();
        job2.setJobTitle("Software Engineer");
        job2.setCompany("Meta");
        job2.setCity("Palo Alto");
        job2.setState("CA");
        job2.setCostOfLivingIndex(9);
        job2.setSalary(100000.0f);
        job2.setBonus(20000.0f);
        job2.setTuitionReimbursement(5000.0f);
        job2.setHealthInsurance(1000.0f);
        job2.setEmployeeDiscount(500.0f);
        job2.setAdoptionAssistance(2000.0f);
        job1.setCurrentJob(1);

        rva.replaceText(R.id.curJobTitleInput, "Software Engineer");
        rva.replaceText(R.id.curCompanyInput, "Meta");
        rva.replaceText(R.id.curCityInput, "Palo Alto");
        rva.replaceText(R.id.curStateInput, "CA");
        rva.replaceText(R.id.curCostOfLivingInput, "9");
        rva.replaceText(R.id.curSalaryInput, "100000");
        rva.replaceText(R.id.curBonusInput, "20000");
        rva.replaceText(R.id.curTuitionInput, "5000");
        rva.replaceText(R.id.curHealthInput, "1000");
        rva.replaceText(R.id.curEpsdInput, "500");
        rva.replaceText(R.id.curAdoptionInput, "2000");

        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);

        ShadowLooper.idleMainLooper();

        List<Job> jobList = jobDatabaseHelper.getAllJobs();
        assertEquals(1, jobList.size());
        assertTrue(job2.equals(jobList.get(0)));

        controller.pause().stop().destroy();
    }

    @Test
    public void testDatabaseContext2() {
        ShadowToast.reset();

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
        job1.setCostOfLivingIndex(9);
        job1.setSalary(150000.0f);
        job1.setBonus(20000.0f);
        job1.setTuitionReimbursement(5000.0f);
        job1.setHealthInsurance(1000.0f);
        job1.setEmployeeDiscount(500.0f);
        job1.setAdoptionAssistance(2000.0f);

        Job job2 = new Job();
        job2.setJobTitle("Software Engineer");
        job2.setCompany("Meta");
        job2.setCity("Palo Alto");
        job2.setState("CA");
        job2.setCostOfLivingIndex(9);
        job2.setSalary(100000.0f);
        job2.setBonus(20000.0f);
        job2.setTuitionReimbursement(5000.0f);
        job2.setHealthInsurance(1000.0f);
        job2.setEmployeeDiscount(500.0f);
        job2.setAdoptionAssistance(2000.0f);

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

        ShadowLooper.idleMainLooper();

        rva.replaceText(R.id.jobTitleInput, "Software Engineer");
        rva.replaceText(R.id.companyInput, "Meta");
        rva.replaceText(R.id.cityInput, "Palo Alto");
        rva.replaceText(R.id.stateInput, "CA");
        rva.replaceText(R.id.costOfLivingInput, "9");
        rva.replaceText(R.id.salaryInput, "100000");
        rva.replaceText(R.id.bonusInput, "20000");
        rva.replaceText(R.id.tuitionInput, "5000");
        rva.replaceText(R.id.healthInput, "1000");
        rva.replaceText(R.id.epsdInput, "500");
        rva.replaceText(R.id.adoptionInput, "2000");

        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);

        ShadowLooper.idleMainLooper();

        // destroy activity
        controller.pause().stop().destroy();

        // Test CompareJobOffer
        Intent compareIntent = new Intent(context, CompareJobOffer.class);
        ActivityController<CompareJobOffer> compareController = Robolectric.buildActivity(CompareJobOffer.class, compareIntent).create().start().resume().visible();
        CompareJobOffer compareJobActivity = compareController.get();
        rva.setActivity(compareJobActivity);

        activityRule.getScenario().onActivity(activity -> {

            List<Job> jobList = jobDatabaseHelper.getAllJobs();
            jobScoreWeights = jobDatabaseHelper.getWeights();

            List<Job> sortedList = new ArrayList<>(jobList);
            Collections.sort(sortedList, (j1, j2) ->
                    Float.compare(j2.computeJobScore(jobScoreWeights), j1.computeJobScore(jobScoreWeights))
            );

            // Get the adapter
            JobRecyclerViewAdapter adapter = new JobRecyclerViewAdapter(sortedList, jobScoreWeights, new JobRecyclerViewAdapter.OnJobSelectedListener() {
                @Override
                public void onJobSelected(Job job, boolean isSelected) {
                }
            });


            // Assert that the adapter is not null
            assertNotNull(adapter);

            // Assert that the adapter has 2 items
            assertEquals(2, adapter.getItemCount());
        });

        // destroy activity
        compareController.pause().stop().destroy();
    }
}
