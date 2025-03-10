package edu.gatech.seclass.jobcompare6300;

import static org.junit.Assert.assertEquals;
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
import org.robolectric.shadows.ShadowLooper;
import org.robolectric.shadows.ShadowToast;

import java.io.File;
import java.util.List;

@RunWith(RobolectricTestRunner.class)
public class CurrentJobDetailsTest {
    private CurrentJobDetails activity;
    private RobolectricViewAssertions rva = new RobolectricViewAssertions();
    private Context context;
    private JobDatabaseHelper jobDatabaseHelper;
    private static final String DATABASE_NAME = "job_database";
    private SQLiteDatabase db;

    @Before
    public void setUp() {
        context = RuntimeEnvironment.getApplication();

        // Delete the database to clear any cached data
        context.deleteDatabase(DATABASE_NAME);

        Intent intent = new Intent(context, CurrentJobDetails.class);
        activity = Robolectric.buildActivity(CurrentJobDetails.class, intent).create().get();
        rva.setActivity(activity);

        jobDatabaseHelper = new JobDatabaseHelper(context);
        db = jobDatabaseHelper.getWritableDatabase();
    }

    @After
    public void tearDown() {

        db.delete("jobs", null, null);
        db.close();
        jobDatabaseHelper.close();

        Context context = RuntimeEnvironment.getApplication();
        File dbFile = context.getDatabasePath(DATABASE_NAME);
        if (dbFile.exists()) {
            dbFile.delete();
        }
    }

    @Test
    public void testCurrentJobOfferInvalidInputs() {
        ShadowToast.reset();

        rva.replaceText(R.id.curJobTitleInput, "2323");
        rva.replaceText(R.id.curCompanyInput, "2323");
        rva.replaceText(R.id.curCityInput, "2323");
        rva.replaceText(R.id.curStateInput, "2323");
        rva.replaceText(R.id.curCostOfLivingInput, "-1");
        rva.replaceText(R.id.curSalaryInput, "-1");
        rva.replaceText(R.id.curBonusInput, "-1");
        rva.replaceText(R.id.curTuitionInput, "-1");
        rva.replaceText(R.id.curHealthInput, "-1");
        rva.replaceText(R.id.curEpsdInput, "-1");
        rva.replaceText(R.id.curAdoptionInput, "-1");

        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);

        ShadowLooper.idleMainLooper();

        rva.assertTextViewError(R.id.curJobTitleInput,"Job Title is missing or has wrong text");
        rva.assertTextViewError(R.id.curCompanyInput,"Company is missing or has wrong text");
        rva.assertTextViewError(R.id.curCityInput,"City is missing or has wrong text");
        rva.assertTextViewError(R.id.curStateInput,"State is missing or has wrong text");
        rva.assertTextViewError(R.id.curCostOfLivingInput,"Cost of Living is missing or has wrong text");
        rva.assertTextViewError(R.id.curSalaryInput,"Salary is missing or has wrong text");
        rva.assertTextViewError(R.id.curBonusInput,"Bonus is missing or has wrong text");
        rva.assertTextViewError(R.id.curTuitionInput,"Tuition is missing or has wrong text");
        rva.assertTextViewError(R.id.curHealthInput,"Health Insurance is missing or has wrong text");
        rva.assertTextViewError(R.id.curEpsdInput,"Employee Discount is missing or has wrong text");
        rva.assertTextViewError(R.id.curAdoptionInput,"Adoption is missing or has wrong text");
    }

    @Test
    public void testCurrentJobOfferValidInputs() {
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
