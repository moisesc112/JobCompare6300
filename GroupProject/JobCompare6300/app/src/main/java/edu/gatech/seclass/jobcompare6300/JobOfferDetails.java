package edu.gatech.seclass.jobcompare6300;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class JobOfferDetails extends AppCompatActivity {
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
        Button btnNavToMain = (Button) findViewById(R.id.mainmenubutton);
        btnNavToMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(JobOfferDetails.this, MainActivity.class);
                startActivity(intent);

            }
        });
        Button btnNavToCancelMain = (Button) findViewById(R.id.cancelbutton);
        btnNavToCancelMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(JobOfferDetails.this, MainActivity.class);
                startActivity(intent);

            }
        });
        Button btnNavToAdjSettings = (Button) findViewById(R.id.compareofferbtn);
        btnNavToAdjSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(JobOfferDetails.this, CompareJobOffer.class);
                startActivity(intent);

            }
        });
    }
}
