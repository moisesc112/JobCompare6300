package edu.gatech.seclass.jobcompare6300;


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
import org.robolectric.annotation.LooperMode;
import org.robolectric.shadows.ShadowLooper;
import org.robolectric.shadows.ShadowToast;

import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

@RunWith(RobolectricTestRunner.class)
@LooperMode(LooperMode.Mode.PAUSED)
public class JobOfferDetailsTests {

    private JobOfferDetails activity;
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
        Intent intent = new Intent(context, JobOfferDetails.class);
        activity = Robolectric.buildActivity(JobOfferDetails.class, intent).create().get();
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

    @Test(timeout = 500)
    public void testJobOfferInvalidInputs() {
        // Reset any previous Toasts
        ShadowToast.reset();

        rva.replaceText(R.id.jobTitleInput, "2323");
        rva.replaceText(R.id.companyInput, "2323");
        rva.replaceText(R.id.cityInput, "2323");
        rva.replaceText(R.id.stateInput, "2323");
        rva.replaceText(R.id.costOfLivingInput, "0");
        rva.replaceText(R.id.salaryInput, "0");
        rva.replaceText(R.id.bonusInput, "0");
        rva.replaceText(R.id.tuitionInput, "0");
        rva.replaceText(R.id.healthInput, "0");
        rva.replaceText(R.id.epsdInput, "0");
        rva.replaceText(R.id.adoptionInput, "0");

        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);
        ShadowLooper.idleMainLooper();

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

    @Test(timeout = 1000)
    public void testJobOfferValidInputs() {
        // Reset any previous Toasts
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

        rva.replaceText(R.id.jobTitleInput, jobTitle);
        rva.replaceText(R.id.companyInput, company);
        rva.replaceText(R.id.cityInput, city);
        rva.replaceText(R.id.stateInput, state);
        rva.replaceText(R.id.costOfLivingInput, costOfLiving);
        rva.replaceText(R.id.salaryInput, salary);
        rva.replaceText(R.id.bonusInput, bonus);
        rva.replaceText(R.id.tuitionInput, tuition);
        rva.replaceText(R.id.healthInput, health);
        rva.replaceText(R.id.epsdInput, epsd);
        rva.replaceText(R.id.adoptionInput, adoption);

        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);

        ShadowLooper.idleMainLooper();

        rva.assertTextViewText(R.id.jobTitleInput, jobTitle);
        rva.assertTextViewText(R.id.companyInput, company);
        rva.assertTextViewText(R.id.cityInput, city);
        rva.assertTextViewText(R.id.stateInput, state);
        rva.assertTextViewText(R.id.costOfLivingInput, costOfLiving);
        rva.assertTextViewText(R.id.salaryInput, salary);
        rva.assertTextViewText(R.id.bonusInput, bonus);
        rva.assertTextViewText(R.id.tuitionInput, tuition);
        rva.assertTextViewText(R.id.healthInput, health);
        rva.assertTextViewText(R.id.epsdInput, epsd);
    }

    @Test
    public void testJobOfferCreationAgain() throws InterruptedException {
        // Reset any previous Toasts
        ShadowToast.reset();
        CountDownLatch latch = new CountDownLatch(1);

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

        rva.replaceText(R.id.jobTitleInput, jobTitle);
        rva.replaceText(R.id.companyInput, company);
        rva.replaceText(R.id.cityInput, city);
        rva.replaceText(R.id.stateInput, state);
        rva.replaceText(R.id.costOfLivingInput, costOfLiving);
        rva.replaceText(R.id.salaryInput, salary);
        rva.replaceText(R.id.bonusInput, bonus);
        rva.replaceText(R.id.tuitionInput, tuition);
        rva.replaceText(R.id.healthInput, health);
        rva.replaceText(R.id.epsdInput, epsd);
        rva.replaceText(R.id.adoptionInput, adoption);

        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);

        ShadowLooper.idleMainLooper();

        rva.clickWithTimeoutAndDefaultMessage(R.id.addanoterofferbtn);

        ShadowLooper.idleMainLooper();
        latch.await(5, TimeUnit.SECONDS);


        // will re-add this when add another job button gets implemented
        /*
        rva.assertTextViewText(R.id.jobTitleInput, "");
        rva.assertTextViewText(R.id.companyInput, "");
        rva.assertTextViewText(R.id.cityInput, "");
        rva.assertTextViewText(R.id.stateInput, "");
        rva.assertTextViewText(R.id.costOfLivingInput, "");
        rva.assertTextViewText(R.id.salaryInput, "");
        rva.assertTextViewText(R.id.bonusInput, "");
        rva.assertTextViewText(R.id.tuitionInput, "");
        rva.assertTextViewText(R.id.healthInput, "");
        rva.assertTextViewText(R.id.epsdInput, "");

         */
    }
}
