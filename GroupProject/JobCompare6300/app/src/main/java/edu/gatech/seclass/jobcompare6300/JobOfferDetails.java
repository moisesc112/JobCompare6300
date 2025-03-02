package edu.gatech.seclass.jobcompare6300;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

import java.util.Objects;
import java.util.UUID;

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

    private JobDatabaseHelper jobDatabaseHelper = new JobDatabaseHelper(this);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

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
                job.setId(UUID.randomUUID().toString()); // this is the primary key used to identify a job in SQLite3

                jobDatabaseHelper.addJob(job);
            }
        });

        mainMenuButton.setOnClickListener(v -> {
            Intent intent = new Intent(JobOfferDetails.this, MainActivity.class);
            startActivity(intent);

        });
        Button cancelButton = findViewById(R.id.cancelbutton);
        cancelButton.setOnClickListener(v -> {
            Intent intent = new Intent(JobOfferDetails.this, MainActivity.class);
            startActivity(intent);
        });

        Button compareButton = findViewById(R.id.compareofferbtn);
        compareButton.setOnClickListener(v -> {
            Intent intent = new Intent(JobOfferDetails.this, CompareJobOffer.class);
            startActivity(intent);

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
                (!decimalsOnly(Objects.requireNonNull(textInputSalary.getText()).toString()) ||
                        !numbersOnly(Objects.requireNonNull(textInputSalary.getText()).toString()))) {
            textInputSalary.setError("Salary is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputBonus.getText()).toString()) ||
                (!decimalsOnly(Objects.requireNonNull(textInputBonus.getText()).toString()) ||
                        !numbersOnly(Objects.requireNonNull(textInputBonus.getText()).toString()))) {
            textInputBonus.setError("Bonus is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputTuition.getText()).toString()) ||
                (!decimalsOnly(Objects.requireNonNull(textInputTuition.getText()).toString()) ||
                        !numbersOnly(Objects.requireNonNull(textInputTuition.getText()).toString()))) {
            textInputTuition.setError("Tuition is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputHealthInsurance.getText()).toString()) ||
                (!decimalsOnly(Objects.requireNonNull(textInputHealthInsurance.getText()).toString()) ||
                        !numbersOnly(Objects.requireNonNull(textInputHealthInsurance.getText()).toString()))) {
            textInputHealthInsurance.setError("Health Insurance is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputEmpDiscount.getText()).toString()) ||
                (!decimalsOnly(Objects.requireNonNull(textInputEmpDiscount.getText()).toString()) ||
                        !numbersOnly(Objects.requireNonNull(textInputEmpDiscount.getText()).toString()))) {
            textInputEmpDiscount.setError("Employee Discount is missing or has wrong text");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputAdoption.getText()).toString()) ||
                (!decimalsOnly(Objects.requireNonNull(textInputAdoption.getText()).toString()) ||
                        !numbersOnly(Objects.requireNonNull(textInputAdoption.getText()).toString()))) {
            textInputAdoption.setError("Adoption is missing or has wrong text");
            isValid = false;
        }

        return isValid;
    }

    private boolean lettersOnly(String text) {
        return text.matches("[a-zA-Z]+");
    }

    private boolean numbersOnly(String text) {
        return text.matches("[0-9]+");
    }

    private boolean decimalsOnly(String text) {
        return text.matches("[0-9]+\\.[0-9]+");
    }
}
