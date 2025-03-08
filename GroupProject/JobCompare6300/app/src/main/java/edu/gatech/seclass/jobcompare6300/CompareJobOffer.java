package edu.gatech.seclass.jobcompare6300;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class CompareJobOffer extends AppCompatActivity {
    private JobDatabaseHelper jobDatabaseHelper;
    private JobScoreWeights jobScoreWeights;
    private RecyclerView recyclerView;
    private JobRecyclerViewAdapter jobRecyclerViewAdapter;
    private List<Job> jobList;
    private List<Job> selectedJobs;
    List<Job> sortedList = new ArrayList<>();

    private TextView job1Title, job1Company, job1Salary, job1Bonus, job1TR, job1HI, job1EPSD, job1CAA, job1Score;
    private TextView job2Title, job2Company, job2Salary, job2Bonus, job2TR, job2HI, job2EPSD, job2CAA, job2Score;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.compare_job_offers);
        Button btnNavToCancelMain = (Button) findViewById(R.id.btnmainmenu);

        jobDatabaseHelper = new JobDatabaseHelper(this);
        recyclerView = findViewById(R.id.recyclerViewJobs);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        jobList = jobDatabaseHelper.getAllJobs();
        jobScoreWeights = jobDatabaseHelper.getWeights();

        selectedJobs = new ArrayList<>();

        // Set up UI elements for job comparison table
        job1Title = findViewById(R.id.Job1Title);
        job1Company = findViewById(R.id.Job1Company);
        job1Salary = findViewById(R.id.Job1AdjustedSalary);
        job1Bonus = findViewById(R.id.Job1AdjustedBonus);
        job1TR = findViewById(R.id.Job1TR);
        job1HI = findViewById(R.id.Job1HI);
        job1EPSD = findViewById(R.id.Job1EPSD);
        job1CAA = findViewById(R.id.Job1CAA);
        job1Score = findViewById(R.id.Job1JobScore);

        job2Title = findViewById(R.id.Job2Title);
        job2Company = findViewById(R.id.Job2Company);
        job2Salary = findViewById(R.id.Job2AdjustedSalary);
        job2Bonus = findViewById(R.id.Job2AdjustedBonus);
        job2TR = findViewById(R.id.Job2TR);
        job2HI = findViewById(R.id.Job2HI);
        job2EPSD = findViewById(R.id.Job2EPSD);
        job2CAA = findViewById(R.id.Job2CAA);
        job2Score = findViewById(R.id.Job2JobScore);

        if (jobList.isEmpty()) {
            Toast.makeText(this, "No jobs found in database", Toast.LENGTH_SHORT).show();
        }
        else {
            updateWeightsAndRefreshList();
        }

        jobRecyclerViewAdapter = new JobRecyclerViewAdapter(sortedList, jobScoreWeights, new JobRecyclerViewAdapter.OnJobSelectedListener() {
            @Override
            public void onJobSelected(Job job, boolean isSelected) {
                if(isSelected) {
                    if (selectedJobs.size() < 2) {
                        selectedJobs.add(job);
                    }
                    else {
                        Toast.makeText(CompareJobOffer.this, "You can only select 2 jobs to compare", Toast.LENGTH_SHORT).show();
                    }
                }
                else {
                    selectedJobs.remove(job);
                }
                // Update the adapter to reflect the change in selection state
                jobRecyclerViewAdapter.notifyDataSetChanged();
                // Disable further selections if two jobs are selected
                if (selectedJobs.size() == 2) {
                    jobRecyclerViewAdapter.disableCheckBoxes();
                }
            }
        });

        recyclerView.setAdapter(jobRecyclerViewAdapter);

        btnNavToCancelMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CompareJobOffer.this, JobsAppMainMenu.class);
                startActivity(intent);

            }
        });

        Button btnNavToCompareTable = (Button) findViewById(R.id.comparebutton);
        Button btnClearSelection = (Button) findViewById(R.id.clearSelectionButton);
        btnNavToCompareTable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedJobs.size() == 2) {
                    Job job1 = selectedJobs.get(0);
                    Job job2 = selectedJobs.get(1);
                    updateComparisonTable(job1, job2);
                    btnNavToCompareTable.setEnabled(false);  // Disable the Compare Jobs button
                    btnClearSelection.setVisibility(View.VISIBLE);  // Show Clear Selection button
                } else {
                    Toast.makeText(CompareJobOffer.this, "Please select two jobs for comparison", Toast.LENGTH_SHORT).show();
                    btnClearSelection.setVisibility(View.GONE);  // Hide Clear Selection button
                }
            }
        });

        btnClearSelection.setOnClickListener(v -> {
            recreate();
        });

    }

    public void updateWeightsAndRefreshList() {
        jobScoreWeights = jobDatabaseHelper.getWeights(); // Fetch latest weights

        // Update the adapter's weights instead of recreating it
        if (jobRecyclerViewAdapter != null) {
            jobRecyclerViewAdapter.jobScoreWeights = jobScoreWeights; // Update the adapter weights
            jobRecyclerViewAdapter.notifyDataSetChanged(); // Refresh RecyclerView
        }

        jobRanking(); // Re-sort jobs based on new weights
    }

    private void jobRanking() {
        //jobScoreWeights = jobDatabaseHelper.getWeights();
        sortedList = new ArrayList<>(jobList);
        Collections.sort(sortedList, new Comparator<Job>() {
            @Override
            public int compare(Job job1, Job job2) {
                Log.d("Job1", "Weights: " + jobDatabaseHelper.getWeights());
                Log.d("Job2", "Salary: " + job2.getAdjustedSalary() + ", Cost of Living Index: " + job2.getCostOfLivingIndex());
                float score1 = job1.computeJobScore(jobScoreWeights);
                float score2 = job2.computeJobScore(jobScoreWeights);
                Log.d("Score1", "Value: " + score1);
                Log.d("Score2", "Value: " + score2);
                return Float.compare(score2, score1);
            }
        });
    }

    private void updateComparisonTable(Job job1, Job job2) {
        // Fill in the Job1 details
        jobScoreWeights = jobDatabaseHelper.getWeights();
        Log.d("UpdateComparisonTable", "Updated Weights: Salary Weight = " + jobScoreWeights.getSalaryWeight());
        job1Title.setText(job1.getJobTitle());
        job1Company.setText(job1.getCompany());
        job1Salary.setText("$" + job1.getAdjustedSalary());
        job1Bonus.setText("$" + job1.getAdjustedBonus());
        job1TR.setText("$" + job1.getTuitionReimbursement());
        job1HI.setText("$" + job1.getHealthInsurance());
        job1EPSD.setText("$" + job1.getEmployeeDiscount());
        job1CAA.setText("$" + job1.getAdoptionAssistance());
        Log.d("ComputeJobScore", "Job1 Title: " + job1.getJobTitle());
        Log.d("ComputeJobScore", "Job1 Weights Used: " + jobScoreWeights.getSalaryWeight());
        Log.d("ComputeJobScore", "Job1 Score: " + job1.computeJobScore(jobScoreWeights));
        Log.d("CompareJobOffer", "Job1 Object Hash: " + job1.hashCode());
        job1Score.setText(String.valueOf(job1.computeJobScore(jobScoreWeights)));

        // Fill in the Job2 details
        job2Title.setText(job2.getJobTitle());
        job2Company.setText(job2.getCompany());
        job2Salary.setText("$" + job2.getAdjustedSalary());
        job2Bonus.setText("$" + job2.getAdjustedBonus());
        job2TR.setText("$" + job2.getTuitionReimbursement());
        job2HI.setText("$" + job2.getHealthInsurance());
        job2EPSD.setText("$" + job2.getEmployeeDiscount());
        job2CAA.setText("$" + job2.getAdoptionAssistance());
        job2Score.setText(String.valueOf(job2.computeJobScore(jobScoreWeights)));
    }

}