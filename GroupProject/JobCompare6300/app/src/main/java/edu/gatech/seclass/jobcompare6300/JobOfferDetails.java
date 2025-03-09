package edu.gatech.seclass.jobcompare6300;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import java.util.Objects;

public class JobOfferDetails extends AppCompatActivity {
    // TextInputEditTexts
    private EditText textInputJobTitle;
    private EditText textInputCompany;
    private EditText textInputCity;
    private EditText textInputState;
    private EditText textInputCostOfLiving;
    private EditText textInputSalary;
    private EditText textInputBonus;
    private EditText textInputTuition;
    private EditText textInputHealthInsurance;
    private EditText textInputEmpDiscount;
    private EditText textInputAdoption;

    // Buttons
    private Button mainMenuButton;
    private Button cancelButton;
    private Button compareOfferButton;
    private Button saveButton;

    private Job job = new Job();

    private JobDatabaseHelper jobDatabaseHelper;
    private List<Job> jobList;

    public JobDatabaseHelper getJobDatabaseHelper() {
        return jobDatabaseHelper;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        jobDatabaseHelper = new JobDatabaseHelper(this);
        setContentView(R.layout.job_offer_details);
        //   ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.), (v, insets) -> {
        //      Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
        //    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
        //    return insets;
        //  });

        textInputJobTitle = findViewById(R.id.jobTitleInput);
        textInputCompany = findViewById(R.id.companyInput);
        textInputCity = findViewById(R.id.cityInput);
        textInputState = findViewById(R.id.stateInput);
        textInputCostOfLiving = findViewById(R.id.costOfLivingInput);
        textInputSalary = findViewById(R.id.salaryInput);
        textInputBonus = findViewById(R.id.bonusInput);
        textInputTuition = findViewById(R.id.tuitionInput);
        textInputHealthInsurance = findViewById(R.id.healthInput);
        textInputEmpDiscount = findViewById(R.id.epsdInput);
        textInputAdoption = findViewById(R.id.adoptionInput);

        // Initialize Buttons
        mainMenuButton = findViewById(R.id.mainmenubutton);
        cancelButton = findViewById(R.id.cancelbutton);
        compareOfferButton = findViewById(R.id.compareofferbtn);
        saveButton = findViewById(R.id.savebutton);

        saveButton.setOnClickListener(v -> {
            if (validateInputs()) {
                job.setJobTitle(Objects.requireNonNull(textInputJobTitle.getText()).toString());
                job.setCompany(Objects.requireNonNull(textInputCompany.getText()).toString());
                job.setCity(Objects.requireNonNull(textInputCity.getText()).toString());
                job.setState(Objects.requireNonNull(textInputState.getText()).toString());
                job.setCostOfLivingIndex(Integer.parseInt(Objects.requireNonNull(textInputCostOfLiving.getText()).toString()));
                job.setSalary(Float.parseFloat(Objects.requireNonNull(textInputSalary.getText()).toString()));
                job.setBonus(Float.parseFloat(Objects.requireNonNull(textInputBonus.getText()).toString()));
                job.setTuitionReimbursement(Float.parseFloat(Objects.requireNonNull(textInputTuition.getText()).toString()));
                job.setHealthInsurance(Float.parseFloat(Objects.requireNonNull(textInputHealthInsurance.getText()).toString()));
                job.setEmployeeDiscount(Float.parseFloat(Objects.requireNonNull(textInputEmpDiscount.getText()).toString()));
                job.setAdoptionAssistance(Float.parseFloat(Objects.requireNonNull(textInputAdoption.getText()).toString()));
                job.setCurrentJob(0);

                if (!theSameJob(job)) {
                    long jobId = jobDatabaseHelper.addJob(job);

                    runOnUiThread(() -> {
                        if (jobId != -1) {
                            Toast.makeText(JobOfferDetails.this, "Job Saved Successfully!", Toast.LENGTH_SHORT).show();
                            jobList = jobDatabaseHelper.getAllJobs();
                            compareOfferButton.setEnabled(!(jobList.size() < 2));
                        } else {
                            Toast.makeText(JobOfferDetails.this, "Error Saving Job", Toast.LENGTH_SHORT).show();
                        }
                    });
                }
                else {
                    Toast.makeText(JobOfferDetails.this, "This is the same job", Toast.LENGTH_SHORT).show();
                }
            }
        });

        mainMenuButton.setOnClickListener(v -> {
            Intent intent = new Intent(JobOfferDetails.this, JobsAppMainMenu.class);
            startActivity(intent);

        });
        Button cancelButton = findViewById(R.id.cancelbutton);
        cancelButton.setOnClickListener(v -> {
            Intent intent = new Intent(JobOfferDetails.this, JobsAppMainMenu.class);
            startActivity(intent);
        });

               jobDatabaseHelper = new JobDatabaseHelper(JobOfferDetails.this);
               jobList = jobDatabaseHelper.getAllJobs();

                    //Button compareButton = findViewById(R.id.compareofferbtn);
               compareOfferButton.setEnabled(!(jobList.size() < 2));
            compareOfferButton.setOnClickListener(v -> {
                        Intent intent = new Intent(JobOfferDetails.this, CompareJobOffer.class);
                        startActivity(intent);

                    });


        Button addAnotherOfferButton = findViewById(R.id.addanoterofferbtn);
        addAnotherOfferButton.setOnClickListener(v -> {
            textInputJobTitle.setText(" ");
            textInputCompany.setText(" ");
            textInputCity.setText(" ");
            textInputState.setText(" ");
            textInputCostOfLiving.setText(" ");
            textInputSalary.setText(" ");
            textInputBonus.setText(" ");
            textInputTuition.setText(" ");
            textInputHealthInsurance.setText(" ");
            textInputEmpDiscount.setText(" ");
            textInputAdoption.setText(" ");

            textInputJobTitle.requestFocus();

            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.showSoftInput(textInputJobTitle, InputMethodManager.SHOW_IMPLICIT);

        });
    }

    private boolean validateInputs() {

        boolean isValid = true;

        if (TextUtils.isEmpty(Objects.requireNonNull(textInputJobTitle.getText()).toString()) ||
                !lettersOnly(Objects.requireNonNull(textInputJobTitle.getText()).toString())) {
            textInputJobTitle.setError("Job Title is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputCompany.getText()).toString()) ||
                !lettersOnly(Objects.requireNonNull(textInputCompany.getText()).toString())) {
            textInputCompany.setError("Company is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputCity.getText()).toString()) ||
                !lettersOnly(Objects.requireNonNull(textInputCity.getText()).toString())) {
            textInputCity.setError("City is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputState.getText()).toString()) ||
                !lettersOnly(Objects.requireNonNull(textInputState.getText()).toString())) {
            textInputState.setError("State is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputCostOfLiving.getText()).toString()) ||
                !numbersOnly(Objects.requireNonNull(textInputCostOfLiving.getText()).toString())) {
            textInputCostOfLiving.setError("Cost of Living is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputSalary.getText()).toString()) ||
                !numbersOnly(Objects.requireNonNull(textInputSalary.getText()).toString())) {
            textInputSalary.setError("Salary is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputBonus.getText()).toString()) ||
                !numbersOnly(Objects.requireNonNull(textInputBonus.getText()).toString())) {
            textInputBonus.setError("Bonus is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputTuition.getText()).toString()) ||
                !numbersOnly(Objects.requireNonNull(textInputTuition.getText()).toString())) {
            textInputTuition.setError("Tuition is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputHealthInsurance.getText()).toString()) ||
                !numbersOnly(Objects.requireNonNull(textInputHealthInsurance.getText()).toString())) {
            textInputHealthInsurance.setError("Health Insurance is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputEmpDiscount.getText()).toString()) ||
                !numbersOnly(Objects.requireNonNull(textInputEmpDiscount.getText()).toString())) {
            textInputEmpDiscount.setError("Employee Discount is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputAdoption.getText()).toString()) ||
                !numbersOnly(Objects.requireNonNull(textInputAdoption.getText()).toString())) {
            textInputAdoption.setError("Adoption is missing or has wrong text");
            isValid = false;
        }

        return isValid;
    }

    private boolean lettersOnly(String text) {
        return text.matches("[a-z A-Z]+");
    }

    private boolean numbersOnly(String text) {
        if (Integer.parseInt(text) <= 0) {
            return false;
        }
        return text.matches("[0-9]+");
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
