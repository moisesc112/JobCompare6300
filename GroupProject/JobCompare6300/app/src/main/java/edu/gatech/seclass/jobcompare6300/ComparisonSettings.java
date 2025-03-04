package edu.gatech.seclass.jobcompare6300;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Objects;

public class ComparisonSettings extends AppCompatActivity {

    private EditText textInputSalaryWeight;
    private EditText textInputBonusWeight;
    private EditText textInputTuitionWeight;
    private EditText textInputHealthInsuranceWeight;
    private EditText textInputEmployeeDiscountWeight;
    private EditText textInputAdoptionWeight;

    private Button cancelButton;
    private Button savebutton;

    public JobDatabaseHelper jobDatabaseHelper;

    public JobDatabaseHelper getJobDatabaseHelper() {
        return jobDatabaseHelper;
    }
    private JobScoreWeights jobScoreWeights = new JobScoreWeights();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        jobDatabaseHelper = new JobDatabaseHelper(this);
        JobScoreWeights currentWeights = jobDatabaseHelper.getWeights();
        setContentView(R.layout.adjust_compare_settings);

        textInputSalaryWeight = findViewById(R.id.salaryWeightInput);
        textInputSalaryWeight.setHint("Current weight is: " + currentWeights.getSalaryWeight());
        textInputBonusWeight = findViewById(R.id.bonusWeightInput);
        textInputBonusWeight.setHint("Current weight is: " + currentWeights.getBonusWeight());
        textInputTuitionWeight = findViewById(R.id.tuitionWeightInput);
        textInputTuitionWeight.setHint("Current weight is: " + currentWeights.getTuitionWeight());
        textInputHealthInsuranceWeight = findViewById(R.id.healthInsuranceWeightInput);
        textInputHealthInsuranceWeight.setHint("Current weight is: " + currentWeights.getHealthInsuranceWeight());
        textInputEmployeeDiscountWeight = findViewById(R.id.employeeDiscountWeightInput);
        textInputEmployeeDiscountWeight.setHint("Current weight is: " + currentWeights.getEmployeeDiscountWeight());
        textInputAdoptionWeight = findViewById(R.id.adoptionWeightInput);
        textInputAdoptionWeight.setHint("Current weight is: " + currentWeights.getAdoptionWeight());

        cancelButton = findViewById(R.id.cancelbutton);
        savebutton = findViewById(R.id.savebutton);

        savebutton.setOnClickListener(v -> {

            if (noInputsEntered()) {
                runOnUiThread(() ->
                        Toast.makeText(ComparisonSettings.this, "No changes made. Click cancel to navigate to main menu.", Toast.LENGTH_SHORT).show()
                );
            }
            else if (validateInputs()) {
                jobScoreWeights.setSalaryWeight(Integer.parseInt(Objects.requireNonNull(textInputSalaryWeight.getText()).toString()));
                jobScoreWeights.setBonusWeight(Integer.parseInt(Objects.requireNonNull(textInputBonusWeight.getText()).toString()));
                jobScoreWeights.setTuitionWeight(Integer.parseInt(Objects.requireNonNull(textInputTuitionWeight.getText()).toString()));
                jobScoreWeights.setHealthInsuranceWeight(Integer.parseInt(Objects.requireNonNull(textInputHealthInsuranceWeight.getText()).toString()));
                jobScoreWeights.setEmployeeDiscountWeight(Integer.parseInt(Objects.requireNonNull(textInputEmployeeDiscountWeight.getText()).toString()));
                jobScoreWeights.setAdoptionWeight(Integer.parseInt(Objects.requireNonNull(textInputAdoptionWeight.getText()).toString()));

                long jobScoreWeightsId = jobDatabaseHelper.addWeights(jobScoreWeights);

                runOnUiThread(() -> {
                    if (jobScoreWeightsId != -1) {
                        Toast.makeText(ComparisonSettings.this, "Comparison Settings Saved Successfully!", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(ComparisonSettings.this, "Error Saving Comparison Settings", Toast.LENGTH_SHORT).show();
                    }
                });

                // Navigate to the main menu
                Intent intent = new Intent(ComparisonSettings.this, JobsAppMainMenu.class);
                startActivity(intent);
                finish();
            }
        });

        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ComparisonSettings.this, JobsAppMainMenu.class);
                startActivity(intent);

            }
        });
    }

    private boolean noInputsEntered() {
        boolean isEmpty = TextUtils.isEmpty(Objects.requireNonNull(textInputSalaryWeight.getText()).toString()) &&
                TextUtils.isEmpty(Objects.requireNonNull(textInputBonusWeight.getText()).toString()) &&
                TextUtils.isEmpty(Objects.requireNonNull(textInputTuitionWeight.getText()).toString()) &&
                TextUtils.isEmpty(Objects.requireNonNull(textInputHealthInsuranceWeight.getText()).toString()) &&
                TextUtils.isEmpty(Objects.requireNonNull(textInputEmployeeDiscountWeight.getText()).toString()) &&
                TextUtils.isEmpty(Objects.requireNonNull(textInputAdoptionWeight.getText()).toString());

        // If all weights are empty, also valid because default is 1 already

        return isEmpty;
    }

    private boolean validateInputs() {

        boolean isValid = true;

        if (TextUtils.isEmpty(Objects.requireNonNull(textInputSalaryWeight.getText()).toString()) ||
                !isValidWeight(Objects.requireNonNull(textInputSalaryWeight.getText()).toString(), textInputSalaryWeight)) {
            textInputSalaryWeight.setError("Salary Weight is missing or is not an integer 0-9");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputBonusWeight.getText()).toString()) ||
                !isValidWeight(Objects.requireNonNull(textInputBonusWeight.getText()).toString(), textInputBonusWeight)) {
            textInputBonusWeight.setError("Bonus Weight is missing or is not an integer 0-9");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputTuitionWeight.getText()).toString()) ||
                !isValidWeight(Objects.requireNonNull(textInputTuitionWeight.getText()).toString(), textInputTuitionWeight)) {
            textInputTuitionWeight.setError("Tuition Weight is missing or is not an integer 0-9");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputHealthInsuranceWeight.getText()).toString()) ||
                !isValidWeight(Objects.requireNonNull(textInputHealthInsuranceWeight.getText()).toString(), textInputHealthInsuranceWeight)) {
            textInputHealthInsuranceWeight.setError("Health Insurance Weight is missing or is not an integer 0-9");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputEmployeeDiscountWeight.getText()).toString()) ||
                !isValidWeight(Objects.requireNonNull(textInputEmployeeDiscountWeight.getText()).toString(), textInputEmployeeDiscountWeight)) {
            textInputEmployeeDiscountWeight.setError("Employee Discount Weight is missing or is not an integer 0-9");
            isValid = false;
        }
        if (TextUtils.isEmpty(Objects.requireNonNull(textInputAdoptionWeight.getText()).toString()) ||
                !isValidWeight(Objects.requireNonNull(textInputAdoptionWeight.getText()).toString(), textInputAdoptionWeight)) {
            textInputAdoptionWeight.setError("Adoption Weight is missing or is not an integer 0-9");
            isValid = false;
        }

        return isValid;
    }

    private boolean isValidWeight(String text, EditText field) {
        if (TextUtils.isEmpty(text)) {
            field.setError("Weight is required");
            return false;
        }

        try {
            int value = Integer.parseInt(text);
            if (value < 0 || value > 9) {
                field.setError("Weight must be between 0 and 9");
                return false;
            }
        } catch (NumberFormatException e) {
            field.setError("Weight must be a valid integer");
            return false;
        }

        return true;
    }
}

