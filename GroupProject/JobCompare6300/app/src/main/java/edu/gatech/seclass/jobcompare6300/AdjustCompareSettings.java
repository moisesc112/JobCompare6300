package edu.gatech.seclass.jobcompare6300;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class AdjustCompareSettings extends AppCompatActivity {

    private JobDatabaseHelper jobDatabaseHelper = new JobDatabaseHelper(this);
    private JobScoreWeights jobScoreWeights = new JobScoreWeights();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.adjust_compare_settings);
        //   ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.), (v, insets) -> {
        //      Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
        //    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
        //    return insets;
        //  });
        Button btnNavToMain = (Button) findViewById(R.id.savebutton);
        btnNavToMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdjustCompareSettings.this, JobsAppMainMenu.class);
                startActivity(intent);

            }
        });
        Button btnNavToCancelMain = (Button) findViewById(R.id.cancelbutton);
        btnNavToCancelMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdjustCompareSettings.this, JobsAppMainMenu.class);
                startActivity(intent);

            }
        });
    }
}

