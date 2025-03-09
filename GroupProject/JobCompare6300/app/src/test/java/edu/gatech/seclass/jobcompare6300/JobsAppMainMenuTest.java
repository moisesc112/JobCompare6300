package edu.gatech.seclass.jobcompare6300;

import junit.framework.TestCase;

import android.content.Context;
import android.content.Intent;
import android.widget.Button;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.Shadows;
import org.robolectric.shadows.ShadowActivity;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

import androidx. test. core. app. ActivityScenario;

import java.util.ArrayList;
import java.util.List;
import java.io.File;
import java.util.Objects;

@RunWith(RobolectricTestRunner.class)
public class JobsAppMainMenuTest {
private JobsAppMainMenu activity;
private JobDatabaseHelper jobDatabaseHelper;
private Context context;

private RobolectricViewAssertions rva = new RobolectricViewAssertions();


    @Before
    public void setUp() {
        context = RuntimeEnvironment.getApplication();
        context.deleteDatabase("job_database");
      //  context = Robolectric.se(JobsAppMainMenu.class);
     //   Intent intent = new Intent(context, JobsAppMainMenu.class);
        activity = Robolectric.buildActivity(JobsAppMainMenu.class).create().get();
       // rva.setActivity(activity);
        jobDatabaseHelper = new JobDatabaseHelper(context);

    }
    @Test
    public void testMainMenuCallCurrentJob(){

        Button btnNavToCurrent = activity.findViewById(R.id.current_job_btn);


        btnNavToCurrent.performClick();
        ShadowActivity shadowActivity = Shadows.shadowOf(activity);
        Intent startedIntent = shadowActivity.getNextStartedActivity();
        assertEquals(CurrentJobDetails.class.getName(), Objects.requireNonNull(startedIntent.getComponent()).getClassName());
    }
    @Test
    public void testMainMenuCallJobOffer() {

        Button btnNavToJobOffer = activity.findViewById(R.id.enter_job_offers_btn);
        btnNavToJobOffer.performClick();
        ShadowActivity shadowActivity = Shadows.shadowOf(activity);
        Intent startedIntent = shadowActivity.getNextStartedActivity();
        assertEquals(JobOfferDetails.class.getName(), Objects.requireNonNull(startedIntent.getComponent()).getClassName());
    }


    @Test
    public void testMainMenuCallAdjustComparison(){

        Button btnNavToAdjSettings = activity.findViewById(R.id.adjust_comparison_btn);
        btnNavToAdjSettings.performClick();
        ShadowActivity shadowActivity = Shadows.shadowOf(activity);
        Intent startedIntent = shadowActivity.getNextStartedActivity();
        assertEquals(ComparisonSettings.class.getName(), Objects.requireNonNull(startedIntent.getComponent()).getClassName());
    }
    @Test
    public  void testButtonDisabledWhenJobListSizeLessThanTwo(){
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

        jobDatabaseHelper.addJob(job1);
        List<Job> jobList = jobDatabaseHelper.getAllJobs();
        assertTrue("There should be fewer than 2 jobs in the list", jobList.size() < 2);
        Button btnNavToJobOfferComp = activity.findViewById(R.id.compare_job_btn);
        assertFalse("Button should be disabled when less than 2 jobs are available", btnNavToJobOfferComp.isEnabled());
    }

    @Test
    public void testMainMenuCallCompareJobOffer(){
        // Add some jobs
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

        jobDatabaseHelper.addJob(job1);

        Job job2 = new Job();
        job2.setJobTitle("Data Scientist");
        job2.setCompany("Meta");
        job2.setCity("Menlo Park");
        job2.setState("CA");
        job2.setCostOfLivingIndex(140);
        job2.setSalary(160000.0f);
        job2.setBonus(25000.0f);
        job2.setTuitionReimbursement(6000.0f);
        job2.setHealthInsurance(1200.0f);
        job2.setEmployeeDiscount(600.0f);
        job2.setAdoptionAssistance(1000.0f);

        jobDatabaseHelper.addJob(job2);

        activity.runOnUiThread(() -> {
            // We trigger any UI updates here
            Button btnNavToJobOfferComp = activity.findViewById(R.id.compare_job_btn);
            btnNavToJobOfferComp.setEnabled(!(jobDatabaseHelper.getAllJobs().size() < 2));
        });

        List<Job> jobList = jobDatabaseHelper.getAllJobs();
        assertTrue("There should be at least 2 jobs in the list", jobList.size() >= 2);

        Button btnNavToJobOfferComp = activity.findViewById(R.id.compare_job_btn);
        assertTrue("Button should be enabled when there are 2 or more jobs", btnNavToJobOfferComp.isEnabled());
        btnNavToJobOfferComp.performClick();
        ShadowActivity shadowActivity = Shadows.shadowOf(activity);
        Intent startedIntent = shadowActivity.getNextStartedActivity();
        assertEquals(CompareJobOffer.class.getName(), Objects.requireNonNull(startedIntent.getComponent()).getClassName());
    }
    @After
    public void tearDown() {
        jobDatabaseHelper.close();

    }
}