package edu.gatech.seclass.jobcompare6300;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class CompareTable extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.compare_table);
        Button btnNavToCancelMain = (Button) findViewById(R.id.gotolistjobsbtn);
        btnNavToCancelMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CompareTable.this, CompareJobOffer.class);
                startActivity(intent);

            }
        });

    }

    private float[] jobRanking(Job job1, Job job2, JobScoreWeights weights) {

        float jobScore1 = ((weights.getSalaryWeight() / 9) * job1.getSalary() +
                (weights.getBonusWeight() / 9) * job1.getBonus() +
                (weights.getTuitionWeight() / 9) * job1.getTuitionReimbursement() +
                (weights.getHealthInsuranceWeight() / 9) * job1.getHealthInsurance() +
                (weights.getEmployeeDiscountWeight() / 9) * job1.getEmployeeDiscount() +
                (weights.getAdoptionWeight() / 9) * (job1.getAdoptionAssistance() / 5));

        float jobScore2 = ((weights.getSalaryWeight() / 9) * job2.getSalary() +
                (weights.getBonusWeight() / 9) * job2.getBonus() +
                (weights.getTuitionWeight() / 9) * job2.getTuitionReimbursement() +
                (weights.getHealthInsuranceWeight() / 9) * job2.getHealthInsurance() +
                (weights.getEmployeeDiscountWeight() / 9) * job2.getEmployeeDiscount() +
                (weights.getAdoptionWeight() / 9) * (job2.getAdoptionAssistance() / 5));

        return new float[]{jobScore1, jobScore2};
    }
}
