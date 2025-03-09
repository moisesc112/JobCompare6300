package edu.gatech.seclass.jobcompare6300;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RuntimeEnvironment;

import java.io.File;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(AndroidJUnit4.class)
public class JobDatabaseHelperTest {

    private JobDatabaseHelper jobDatabaseHelper;
    private static final String DATABASE_NAME = "job_database";
    private SQLiteDatabase db;

    @Before
    public void setUp() {
        Context context = RuntimeEnvironment.getApplication();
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

    @Test
    public void testAddJob() {
        Job job = new Job();
        job.setJobTitle("Software Engineer");
        job.setCompany("Google");
        job.setCity("Mountain View");
        job.setState("CA");
        job.setCostOfLivingIndex(150);
        job.setSalary(150000.0f);
        job.setBonus(20000.0f);
        job.setTuitionReimbursement(5000.0f);
        job.setHealthInsurance(1000.0f);
        job.setEmployeeDiscount(500.0f);
        job.setAdoptionAssistance(2000.0f);

        long jobId = jobDatabaseHelper.addJob(job);

        assertTrue(jobId > 0);
    }

    @Test
    public void testAddWeights() {
        JobScoreWeights weights = new JobScoreWeights();
        weights.setId("1");
        weights.setSalaryWeight(4);
        weights.setBonusWeight(3);
        weights.setTuitionWeight(2);
        weights.setHealthInsuranceWeight(1);
        weights.setEmployeeDiscountWeight(1);
        weights.setAdoptionWeight(1);

        long id = jobDatabaseHelper.addWeights(weights);

        assertEquals(1, id);
    }

    @Test
    public void testGetAllWeights() {
        JobScoreWeights weights = new JobScoreWeights();
        weights.setId("1");
        weights.setSalaryWeight(4);
        weights.setBonusWeight(3);
        weights.setTuitionWeight(2);
        weights.setHealthInsuranceWeight(1);
        weights.setEmployeeDiscountWeight(1);
        weights.setAdoptionWeight(1);

        jobDatabaseHelper.addWeights(weights);

        JobScoreWeights retrievedWeights = jobDatabaseHelper.getWeights();

        assertTrue(weights.equals(retrievedWeights));

    }

    @Test
    public void testGetAllJobs() {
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

        List<Job> jobList = jobDatabaseHelper.getAllJobs();

        assertEquals(2, jobList.size());
        assertTrue(job1.equals(jobList.get(0)));
        assertTrue(job2.equals(jobList.get(1)));
    }
}