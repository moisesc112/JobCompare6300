package edu.gatech.seclass.jobcompare6300;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class CompareJobOffer extends AppCompatActivity {
    private JobDatabaseHelper jobDatabaseHelper;
    private RecyclerView recyclerView;
    private JobRecyclerViewAdapter jobRecyclerViewAdapter;
    private List<Job> jobList;
    private List<Job> selectedJobs;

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
        selectedJobs = new ArrayList<>();

        if (jobList.isEmpty()) {
            Toast.makeText(this, "No jobs found in database", Toast.LENGTH_SHORT).show();
        }

        jobRecyclerViewAdapter = new JobRecyclerViewAdapter(jobList, new JobRecyclerViewAdapter.OnJobSelectedListener() {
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
        btnNavToCompareTable.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CompareJobOffer.this, CompareTable.class);
                startActivity(intent);

            }
        });

    }

}