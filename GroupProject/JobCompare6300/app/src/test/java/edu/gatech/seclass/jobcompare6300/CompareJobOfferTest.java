package edu.gatech.seclass.jobcompare6300;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.*;

import android.content.Context;
import android.content.Intent;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.MockitoAnnotations;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.LooperMode;
import org.robolectric.shadows.ShadowToast;

@RunWith(RobolectricTestRunner.class)
@LooperMode(LooperMode.Mode.PAUSED)
public class CompareJobOfferTest {
    private CompareJobOffer activity;
    private JobScoreWeights mockWeights;
    private RobolectricViewAssertions rva = new RobolectricViewAssertions();
    private Context context;

    @Before
    public void setUp() {
        context = RuntimeEnvironment.getApplication();

        // Delete the database to clear any cached data
        context.deleteDatabase("job_database");

        Intent intent = new Intent(context, CompareJobOffer.class);
        activity = Robolectric.buildActivity(CompareJobOffer.class, intent).create().get();
        rva.setActivity(activity);
        MockitoAnnotations.openMocks(this);
        mockWeights = mock(JobScoreWeights.class);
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
}

