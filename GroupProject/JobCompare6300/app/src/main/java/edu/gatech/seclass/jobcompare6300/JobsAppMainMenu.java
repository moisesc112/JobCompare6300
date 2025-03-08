package edu.gatech.seclass.jobcompare6300;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.List;

public class JobsAppMainMenu extends AppCompatActivity {
    // TODO: define jobOffers and currentJob here
    private List<Job> jobList;
    private JobDatabaseHelper jobDatabaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnNavToCurrent = (Button) findViewById(R.id.current_job_btn);
        btnNavToCurrent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(JobsAppMainMenu.this, CurrentJobDetails.class);
                startActivity(intent);

            }
        });
        Button btnNavToJobOffer = (Button) findViewById(R.id.enter_job_offers_btn);
        btnNavToJobOffer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(JobsAppMainMenu.this, JobOfferDetails.class);
                startActivity(intent);

            }
        });
        Button btnNavToAdjSettings = (Button) findViewById(R.id.adjust_comparison_btn);
        btnNavToAdjSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(JobsAppMainMenu.this, ComparisonSettings.class);
                startActivity(intent);

            }
        });
        jobDatabaseHelper = new JobDatabaseHelper(this);
        jobList = jobDatabaseHelper.getAllJobs();
        Button btnNavToJobOfferComp = (Button) findViewById(R.id.compare_job_btn);
        btnNavToJobOfferComp.setEnabled(!(jobList.size() <2));
        btnNavToJobOfferComp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(JobsAppMainMenu.this, CompareJobOffer.class);
                startActivity(intent);

            }
        });

    }
}