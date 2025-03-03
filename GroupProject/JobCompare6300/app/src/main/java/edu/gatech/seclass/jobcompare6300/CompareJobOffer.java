package edu.gatech.seclass.jobcompare6300;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class CompareJobOffer extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.compare_job_offers);
        Button btnNavToCancelMain = (Button) findViewById(R.id.btnmainmenu);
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