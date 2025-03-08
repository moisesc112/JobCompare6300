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
public class CompareJobOfferTest {
    private CompareJobOffer activity;
    private JobDatabaseHelper jobDatabaseHelper;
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

        jobDatabaseHelper = new JobDatabaseHelper(context);
    }

    @Test
    public void testCompareJobOfferValidInputs() {
        ShadowToast.reset();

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

        rva.assertTextViewText(R.id.curJobTitleInput, jobTitle);
        rva.assertTextViewText(R.id.curCompanyInput, company);
        rva.assertTextViewText(R.id.curCityInput, city);
        rva.assertTextViewText(R.id.curStateInput, state);
        rva.assertTextViewText(R.id.curCostOfLivingInput, costOfLiving);
        rva.assertTextViewText(R.id.curSalaryInput, salary);
        rva.assertTextViewText(R.id.curBonusInput, bonus);
        rva.assertTextViewText(R.id.curTuitionInput, tuition);
        rva.assertTextViewText(R.id.curHealthInput, health);
        rva.assertTextViewText(R.id.curEpsdInput, epsd);
        rva.assertTextViewText(R.id.curAdoptionInput, adoption);
    }
}

