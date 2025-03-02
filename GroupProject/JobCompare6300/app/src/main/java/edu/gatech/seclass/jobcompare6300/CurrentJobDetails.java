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

public class CurrentJobDetails extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.current_job_details);
     //   ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.), (v, insets) -> {
      //      Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
        //    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
        //    return insets;
      //  });
        Button btnNavToMain = (Button) findViewById(R.id.savebutton);
        btnNavToMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // 1. validate the text inputs
                // 2. update the current job object


                Intent intent = new Intent(CurrentJobDetails.this, JobsAppMainMenu.class);
                startActivity(intent);

            }
        });
        Button btnNavToCancelMain = (Button) findViewById(R.id.cancelbutton);
        btnNavToCancelMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CurrentJobDetails.this, JobsAppMainMenu.class);
                startActivity(intent);

            }
        });
    }
}
