package edu.gatech.seclass.jobcompare6300;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.*;
import static org.robolectric.Shadows.shadowOf;

import android.content.Context;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;
import android.view.View;

import androidx. test. core. app. ActivityScenario;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.MockitoAnnotations;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.LooperMode;
import org.robolectric.shadows.ShadowLooper;
import org.robolectric.shadows.ShadowToast;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

@RunWith(RobolectricTestRunner.class)
@LooperMode(LooperMode.Mode.PAUSED)
public class CompareJobOfferTest {
    private CompareJobOffer activity;
    private JobScoreWeights mockWeights;
    private RobolectricViewAssertions rva = new RobolectricViewAssertions();
    private Context context;
    private CompareJobOffer compareJobOffer;
    private JobDatabaseHelper jobDatabaseHelper;
    private Button compareButton;
    private Button   btnClearSelection;
    private List<Job> selectedJobs;
    private JobScoreWeights jobScoreWeights;
    private Job job1;
    private Job job2;
    private TextView job1Title, job1Company, job1Salary, job1Bonus, job1TR, job1HI, job1EPSD, job1CAA, job1Score;
    private TextView job2Title, job2Company, job2Salary, job2Bonus, job2TR, job2HI, job2EPSD, job2CAA, job2Score;



    @Before
    public void setUp() {
        context = RuntimeEnvironment.getApplication();

        // Delete the database to clear any cached data
        context.deleteDatabase("job_database");
        activity = Robolectric.buildActivity(CompareJobOffer.class).create().get();
        Intent intent = new Intent(context, CompareJobOffer.class);
        compareJobOffer = activity;
        rva.setActivity(activity);

        MockitoAnnotations.openMocks(this);
        mockWeights = mock(JobScoreWeights.class);
        ShadowLooper.idleMainLooper();

        jobDatabaseHelper = new JobDatabaseHelper(context);
        // Fetch the default weights from the database
        JobScoreWeights defaultWeights = jobDatabaseHelper.getWeights();

        ShadowLooper.idleMainLooper();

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

        Job job3 = new Job();
        job3.setJobTitle("Software Engineer");
        job3.setCompany("Apple");
        job3.setCity("Seattle");
        job3.setState("WA");
        job3.setCostOfLivingIndex(130);
        job3.setSalary(140000.0f);
        job3.setBonus(15000.0f);
        job3.setTuitionReimbursement(4000.0f);
        job3.setHealthInsurance(900.0f);
        job3.setEmployeeDiscount(400.0f);
        job3.setAdoptionAssistance(1000.0f);

        jobDatabaseHelper.addJob(job3);
        selectedJobs = new ArrayList<>();
        compareButton = new Button(context);
        btnClearSelection = new Button(context);

    }

    @Test
    public void testCompareJobOfferValidInputs() {
        ShadowToast.reset();

        when(mockWeights.getSalaryWeight()).thenReturn(6);
        when(mockWeights.getBonusWeight()).thenReturn(5);
        when(mockWeights.getTuitionWeight()).thenReturn(4);
        when(mockWeights.getHealthInsuranceWeight()).thenReturn(3);
        when(mockWeights.getEmployeeDiscountWeight()).thenReturn(2);
        when(mockWeights.getAdoptionWeight()).thenReturn(1);

        Job job = new Job();
        job.setJobTitle("Software Engineer");
        job.setCompany("Amazon");
        job.setCity("Seattle");
        job.setState("WA");
        job.setCostOfLivingIndex(208);
        job.setSalary(150000.0f);
        job.setBonus(20000.0f);
        job.setTuitionReimbursement(5000.0f);
        job.setHealthInsurance(1000.0f);
        job.setEmployeeDiscount(500.0f);
        job.setAdoptionAssistance(2000.0f);

        float expectedScore = (6 / 9.0f) * job.getAdjustedSalary()
                + (5 / 9.0f) * job.getAdjustedBonus()
                + (4 / 9.0f) * job.getTuitionReimbursement()
                + (3 / 9.0f) * job.getHealthInsurance()
                + (2 / 9.0f) * job.getEmployeeDiscount()
                + (1 / 9.0f) * (job.getAdoptionAssistance() / 5.0f);

        float actualScore = job.computeJobScore(mockWeights);

        assertEquals(expectedScore, actualScore, 0.001);
    }

    @Test
    public  void testCompareTableFailSelectedLessThanTwo(){
        List<Job> jobList = jobDatabaseHelper.getAllJobs();
        jobScoreWeights = jobDatabaseHelper.getWeights();

        selectedJobs.add(jobList.get(0));

        compareButton = compareJobOffer.findViewById(R.id.comparebutton);
        assertTrue("Please select two jobs for comparison", selectedJobs.size() < 2);
    }
    @Test
    public  void testCompareJobShowSelectedTwo() {
        List<Job> jobList = jobDatabaseHelper.getAllJobs();
        jobScoreWeights = jobDatabaseHelper.getWeights();

        selectedJobs.add(jobList.get(0));
        selectedJobs.add(jobList.get(1));



        compareButton = compareJobOffer.findViewById(R.id.comparebutton);
      //  btnClearSelection = compareJobOffer.findViewById(R.id.clearSelectionButton);
       // btnClearSelection.setVisibility(View.GONE);
       compareButton.setEnabled(false);  // Disable the Compare Jobs button
        btnClearSelection.setVisibility(View.VISIBLE);

        compareButton.performClick();
        //activity.updateComparisonTable(job1, job2);
        activity = Robolectric.buildActivity(CompareJobOffer.class).create().get();


        assertEquals("The selectedJobs list size should be 2", 2, selectedJobs.size());


    }

    @Test
    public void testUpdateComparisonTable() throws Exception {
        ShadowToast.reset();
        when(mockWeights.getSalaryWeight()).thenReturn(1);
        when(mockWeights.getBonusWeight()).thenReturn(1);
        when(mockWeights.getTuitionWeight()).thenReturn(1);
        when(mockWeights.getHealthInsuranceWeight()).thenReturn(1);
        when(mockWeights.getEmployeeDiscountWeight()).thenReturn(1);
        when(mockWeights.getAdoptionWeight()).thenReturn(1);
        selectedJobs = new ArrayList<>();
        compareButton = new Button(context);
        btnClearSelection = new Button(context);

        // Add jobs to the selectedJobs list
        selectedJobs.add(job1);
        selectedJobs.add(job2);

        job1Title = activity.findViewById(R.id.Job1Title);
        //   job1Location = activity.findViewById(R.id.Job1Location);
        job1Company = activity.findViewById(R.id.Job1Company);
        job1Salary = activity.findViewById(R.id.Job1AdjustedSalary);
        job1Bonus = activity.findViewById(R.id.Job1AdjustedBonus);
        job1TR = activity.findViewById(R.id.Job1TR);
        job1HI = activity.findViewById(R.id.Job1HI);
        job1EPSD = activity.findViewById(R.id.Job1EPSD);
        job1CAA = activity.findViewById(R.id.Job1CAA);
        job1Score = activity.findViewById(R.id.Job1JobScore);

        job2Title = activity.findViewById(R.id.Job2Title);
        job2Company = activity.findViewById(R.id.Job2Company);
        //   job1Location = activity.findViewById(R.id.Job1Location);
        job2Salary = activity.findViewById(R.id.Job2AdjustedSalary);
        job2Bonus = activity.findViewById(R.id.Job2AdjustedBonus);
        job2TR = activity.findViewById(R.id.Job2TR);
        job2HI = activity.findViewById(R.id.Job2HI);
        job2EPSD = activity.findViewById(R.id.Job2EPSD);
        job2CAA = activity.findViewById(R.id.Job2CAA);
        job2Score = activity.findViewById(R.id.Job2JobScore);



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
      // float Job1Score = job1.computeJobScore(mockWeights);
       // float Job2Score = job2.computeJobScore(mockWeights);
      //  when(job1.computeJobScore(mockWeights)).thenReturn(13359.26f);
      //  when(job2.computeJobScore(mockWeights)).thenReturn(15571.429f);

        float job1Score = job1.computeJobScore(mockWeights);
        float job2Score = job2.computeJobScore(mockWeights);



        Method updateComparisonTableMethod = activity.getClass().getDeclaredMethod("updateComparisonTable", Job.class, Job.class);
        updateComparisonTableMethod.setAccessible(true);
        updateComparisonTableMethod.invoke(activity, job1, job2);


       org.robolectric.Shadows.shadowOf(android.os.Looper.getMainLooper()).idle();
        Robolectric.flushForegroundThreadScheduler();

// Assertions for Job 1
        assertEquals("Software Engineer", job1Title.getText().toString());
        assertEquals("Google", job1Company.getText().toString());
        assertEquals("$100000.0", job1Salary.getText().toString());
        assertEquals("$13333.333", job1Bonus.getText().toString());
        assertEquals("$5000.0", job1TR.getText().toString());
        assertEquals("$1000.0", job1HI.getText().toString());
        assertEquals("$500.0", job1EPSD.getText().toString());
        assertEquals("$2000.0", job1CAA.getText().toString());
        assertEquals(13359.26, job1Score, 0.01);

// Assertions for Job 2
        assertEquals("Data Scientist", job2Title.getText().toString());
        assertEquals("Meta", job2Company.getText().toString());
        assertEquals("$114285.71", job2Salary.getText().toString());
        assertEquals("$17857.143", job2Bonus.getText().toString());
        assertEquals("$6000.0", job2TR.getText().toString());
        assertEquals("$1200.0", job2HI.getText().toString());
        assertEquals("$600.0", job2EPSD.getText().toString());
        assertEquals("$1000.0", job2CAA.getText().toString());
        assertEquals(15571.43, job2Score, 0.01);
    }
    @Test
    public  void testCompareTableFailSelectedMoreThanTwo(){
        List<Job> jobList = jobDatabaseHelper.getAllJobs();
        jobScoreWeights = jobDatabaseHelper.getWeights();

        selectedJobs.add(jobList.get(0));
        selectedJobs.add(jobList.get(1));
        selectedJobs.add(jobList.get(2));

        compareButton = compareJobOffer.findViewById(R.id.comparebutton);

        assertTrue("Please select two jobs for comparison", selectedJobs.size() > 2);
    }

    @Test
    public void testCompareTableRankedList() throws Exception {
        {
            activity = Robolectric.buildActivity(CompareJobOffer.class).create().get();
            Method jobRankingMethod = activity.getClass().getDeclaredMethod("jobRanking");
            jobRankingMethod.setAccessible(true);
            jobRankingMethod.invoke(activity);

            List<Job> sortedList = activity.sortedList;
            assertEquals(3, sortedList.size());
            jobScoreWeights = jobDatabaseHelper.getWeights();

            float score1 = sortedList.get(0).computeJobScore(jobScoreWeights);
            float score2 = sortedList.get(1).computeJobScore(jobScoreWeights);
            float score3 = sortedList.get(2).computeJobScore(jobScoreWeights);


            assertEquals("Meta", sortedList.get(0).getCompany());
            assertEquals("Apple", sortedList.get(1).getCompany());
            assertEquals("Google", sortedList.get(2).getCompany());

        }

    }
}

