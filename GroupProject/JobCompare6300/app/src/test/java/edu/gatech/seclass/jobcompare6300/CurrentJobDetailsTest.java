package edu.gatech.seclass.jobcompare6300;

import android.content.Context;
import android.content.Intent;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;

@RunWith(RobolectricTestRunner.class)
public class CurrentJobDetailsTest {
    private CurrentJobDetails activity;
    private RobolectricViewAssertions rva = new RobolectricViewAssertions();

    @Before
    public void setUp() {
        Context context = RuntimeEnvironment.getApplication();

        Intent intent = new Intent(context, CurrentJobDetails.class);
        activity = Robolectric.buildActivity(CurrentJobDetails.class, intent).create().get();
        rva.setActivity(activity);
    }

    @Test
    public void testCurrentJobOfferInvalidInputs() {
        rva.replaceText(R.id.curJobTitleInput, "2323");
        rva.replaceText(R.id.curCompanyInput, "2323");
        rva.replaceText(R.id.curCityInput, "2323");
        rva.replaceText(R.id.curStateInput, "2323");
        rva.replaceText(R.id.curCostOfLivingInput, "hi there");
        rva.replaceText(R.id.curSalaryInput, "hi there");
        rva.replaceText(R.id.curBonusInput, "hi there");
        rva.replaceText(R.id.curTuitionInput, "hi there");
        rva.replaceText(R.id.curHealthInput, "hi there");
        rva.replaceText(R.id.curEpsdInput, "hi there");
        rva.replaceText(R.id.curAdoptionInput, "hi there");

        rva.clickWithTimeoutAndDefaultMessage(R.id.savebutton);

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
        String jobTitle = "Software Engineer";
        String company = "Google";
        String city = "Atlanta";
        String state = "GA";
        String costOfLiving = "100";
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
