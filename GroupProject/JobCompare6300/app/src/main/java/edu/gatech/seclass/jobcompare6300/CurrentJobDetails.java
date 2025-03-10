package edu.gatech.seclass.jobcompare6300;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class CurrentJobDetails extends AppCompatActivity {

    // Declare EditText variables for each input field
    private EditText curJobTitleInput;
    private EditText curCompanyInput;
    private EditText curCityInput;
    private EditText curStateInput;
    private EditText curCostOfLivingInput;
    private EditText curSalaryInput;
    private EditText curBonusInput;
    private EditText curTuitionInput;
    private EditText curHealthInsuranceInput;
    private EditText curEmpDiscountInput;
    private EditText curAdoptionInput;

    // Declare Button variables
    private Button btnSave;
    private Button btnCancel;

    private Job job;
    private JobDatabaseHelper jobDatabaseHelper;

    private boolean currentJobExists = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.current_job_details);
        job = new Job();
        // This singleton is used to access the database, so this should give us access to all jobs saved
        jobDatabaseHelper = new JobDatabaseHelper(this);

        // Initialize EditText variables by finding their IDs
        curJobTitleInput = findViewById(R.id.curJobTitleInput);
        curCompanyInput = findViewById(R.id.curCompanyInput);
        curCityInput = findViewById(R.id.curCityInput);
        curStateInput = findViewById(R.id.curStateInput);
        curCostOfLivingInput = findViewById(R.id.curCostOfLivingInput);
        curSalaryInput = findViewById(R.id.curSalaryInput);
        curBonusInput = findViewById(R.id.curBonusInput);
        curTuitionInput = findViewById(R.id.curTuitionInput);
        curHealthInsuranceInput = findViewById(R.id.curHealthInput);
        curEmpDiscountInput = findViewById(R.id.curEpsdInput);
        curAdoptionInput = findViewById(R.id.curAdoptionInput);


        // Initialize Button variables by finding their IDs
        btnSave = findViewById(R.id.savebutton);
        btnCancel = findViewById(R.id.cancelbutton);

        if (jobDatabaseHelper.getAllJobs().size() > 0) {

            for (Job j : jobDatabaseHelper.getAllJobs()) {
                if (j.getCurrentJob() == 1) {
                    curJobTitleInput.setText(j.getJobTitle());
                    curCompanyInput.setText(j.getCompany());
                    curCityInput.setText(j.getCity());
                    curStateInput.setText(j.getState());
                    curCostOfLivingInput.setText(String.valueOf(j.getCostOfLivingIndex()));
                    curSalaryInput.setText(String.valueOf(j.getSalary()));
                    curBonusInput.setText(String.valueOf(j.getBonus()));
                    curTuitionInput.setText(String.valueOf(j.getTuitionReimbursement()));
                    curHealthInsuranceInput.setText(String.valueOf(j.getHealthInsurance()));
                    curEmpDiscountInput.setText(String.valueOf(j.getEmployeeDiscount()));
                    curAdoptionInput.setText(String.valueOf(j.getAdoptionAssistance()));
                    job.setId(j.getId());
                    currentJobExists = true;
                }
            }
        }

        btnSave.setOnClickListener(v -> {

            if (validateInputs()) {
                job.setJobTitle(Objects.requireNonNull(curJobTitleInput.getText()).toString());
                job.setCompany(Objects.requireNonNull(curCompanyInput.getText()).toString());
                job.setCity(Objects.requireNonNull(curCityInput.getText()).toString());
                job.setState(Objects.requireNonNull(curStateInput.getText()).toString());
                job.setCostOfLivingIndex(Integer.parseInt(Objects.requireNonNull(curCostOfLivingInput.getText()).toString()));
                job.setSalary(Float.parseFloat(Objects.requireNonNull(curSalaryInput.getText()).toString()));
                job.setBonus(Float.parseFloat(Objects.requireNonNull(curBonusInput.getText()).toString()));
                job.setTuitionReimbursement(Float.parseFloat(Objects.requireNonNull(curTuitionInput.getText()).toString()));
                job.setHealthInsurance(Float.parseFloat(Objects.requireNonNull(curHealthInsuranceInput.getText()).toString()));
                job.setEmployeeDiscount(Float.parseFloat(Objects.requireNonNull(curEmpDiscountInput.getText()).toString()));
                job.setAdoptionAssistance(Float.parseFloat(Objects.requireNonNull(curAdoptionInput.getText()).toString()));
                job.setCurrentJob(1);

                // if a current job is not available then add it to the database
                if (!currentJobExists) {
                    long jobId = jobDatabaseHelper.addJob(job);
                    runOnUiThread(() -> {
                        if (jobId != -1) {
                            Toast.makeText(CurrentJobDetails.this, "Job Saved Successfully!", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(CurrentJobDetails.this, JobsAppMainMenu.class);
                            startActivity(intent);
                        } else {
                            Toast.makeText(CurrentJobDetails.this, "Error Saving Job", Toast.LENGTH_SHORT).show();
                        }
                    });
                } else {
                    long jobId = jobDatabaseHelper.updateJob(job);
                    runOnUiThread(() -> {
                        if (jobId != -1) {
                            Toast.makeText(CurrentJobDetails.this, "Job Updated Successfully!", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(CurrentJobDetails.this, JobsAppMainMenu.class);
                            startActivity(intent);
                        } else {
                            Toast.makeText(CurrentJobDetails.this, "Error Updating Job", Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }

        });

        Button btnNavToCancelMain = (Button) findViewById(R.id.cancelbutton);
        btnNavToCancelMain.setOnClickListener(v -> {
            Intent intent = new Intent(CurrentJobDetails.this, JobsAppMainMenu.class);
            startActivity(intent);

        });
    }

    private boolean validateInputs() {

        boolean isValid = true;

        if (TextUtils.isEmpty(Objects.requireNonNull(curJobTitleInput.getText()).toString()) ||
                !lettersOnly(Objects.requireNonNull(curJobTitleInput.getText()).toString())) {
            curJobTitleInput.setError("Job Title is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(curCompanyInput.getText()).toString()) ||
                !lettersOnly(Objects.requireNonNull(curCompanyInput.getText()).toString())) {
            curCompanyInput.setError("Company is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(curCityInput.getText()).toString()) ||
                !lettersOnly(Objects.requireNonNull(curCityInput.getText()).toString())) {
            curCityInput.setError("City is missing or has wrong text");
            isValid = false;
        }
        if(TextUtils.isEmpty(Objects.requireNonNull(curStateInput.getText()).toString()) ||
                !lettersOnly(Objects.requireNonNull(curStateInput.getText()).toString())) {
            curStateInput.setError("State is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(curCostOfLivingInput.getText()).toString()) ||
                !numbersOnly(Objects.requireNonNull(curCostOfLivingInput.getText()).toString())) {
            curCostOfLivingInput.setError("Cost of Living is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(curSalaryInput.getText()).toString()) ||
                !numbersOnly(Objects.requireNonNull(curSalaryInput.getText()).toString())) {
            curSalaryInput.setError("Salary is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(curBonusInput.getText()).toString()) ||
                !numbersOnly(Objects.requireNonNull(curBonusInput.getText()).toString())) {
            curBonusInput.setError("Bonus is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(curHealthInsuranceInput.getText()).toString()) ||
                !numbersOnly(Objects.requireNonNull(curHealthInsuranceInput.getText()).toString())) {
            curHealthInsuranceInput.setError("Health Insurance is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(curEmpDiscountInput.getText()).toString()) ||
                !numbersOnly(Objects.requireNonNull(curEmpDiscountInput.getText()).toString())) {
            curEmpDiscountInput.setError("Employee Discount is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(curTuitionInput.getText()).toString()) ||
                !numbersOnly(Objects.requireNonNull(curTuitionInput.getText()).toString())) {
            curTuitionInput.setError("Tuition is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(curAdoptionInput.getText()).toString()) ||
                !numbersOnly(Objects.requireNonNull(curAdoptionInput.getText()).toString())) {
            curAdoptionInput.setError("Adoption is missing or has wrong text");
            isValid = false;
        }

        return isValid;
    }

    private boolean lettersOnly(String text) {
        return text.matches("[a-z A-Z]+");
    }

    private boolean numbersOnly(String text) {
        Log.d("numbersOnly", "Input: " + text);
        if (Float.parseFloat(text) < 0) {
            return false;
        }
        return text.matches("^([0-9]+(\\.[0-9]*)?|\\.[0-9]+)$");
    }

    private boolean theSameJob(Job job) {
        boolean theSame = false;
        for (Job j : jobDatabaseHelper.getAllJobs()) {
            if (job.equals(j)) {
                theSame = true;
            }
        }
        return theSame;
    }
}
