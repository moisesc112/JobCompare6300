package edu.gatech.seclass.jobcompare6300;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class JobRecyclerViewAdapter extends RecyclerView.Adapter<JobRecyclerViewAdapter.JobViewHolder> {
    public List<Job> jobList;
    private OnJobSelectedListener onJobSelectedListener;
    private boolean areCheckBoxesDisabled = false; // flag to disable checkboxes
    JobScoreWeights jobScoreWeights;

    public JobRecyclerViewAdapter(List<Job> jobList, JobScoreWeights jobScoreWeights, OnJobSelectedListener listener) {
        this.jobList = jobList;
        this.onJobSelectedListener = listener;
        this.jobScoreWeights = jobScoreWeights;
    }

    public interface OnJobSelectedListener {
        void onJobSelected(Job job, boolean isSelected);
    }


    @NonNull
    @Override
    public JobRecyclerViewAdapter.JobViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.job_list_item, parent, false);
        return new JobViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JobViewHolder holder, int position){

        Job job = jobList.get(position);
        if (job.getCurrentJob() != 1){
            holder.jobTitle.setText(job.getJobTitle());
            Log.d("CurrentJob", "Title: " + job.getCurrentJob());
        }
        else{
            holder.jobTitle.setText("Current Job: " + job.getJobTitle());
            Log.d("CurrentJob", "Title: " + job.getCurrentJob());
        }
        holder.jobCompany.setText(job.getCompany());
        //holder.jobScore.setText(String.format("%.2f", jobScoreValue));
        //float jobScoreValue = job.computeJobScore(jobScoreWeights);
        Log.d("RecyclerViewAdapter", "Job Title: " + job.getJobTitle());
        Log.d("RecyclerViewAdapter", "Weights Used: " + jobScoreWeights.getSalaryWeight());
        Log.d("RecyclerViewAdapter", "Computed Score: " + job.computeJobScore(jobScoreWeights));
        Log.d("RecyclerViewAdapter", "Job Object Hash: " + job.hashCode());
        holder.jobScore.setText("Score: " + String.format("%.2f", job.computeJobScore(jobScoreWeights)));

        holder.checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (!areCheckBoxesDisabled) {
                onJobSelectedListener.onJobSelected(job, isChecked);
            } else {
                buttonView.setChecked(false); // Prevent selection if disabled
            }
        });

    }

    @Override
    public int getItemCount() {
        return jobList.size();
    }

    public static class JobViewHolder extends RecyclerView.ViewHolder {
        TextView jobTitle;
        TextView jobCompany;
        TextView jobScore;
        CheckBox checkBox;

        JobViewHolder(View itemView){
            super(itemView);
            jobTitle = itemView.findViewById(R.id.jobTitle);
            jobCompany = itemView.findViewById(R.id.jobCompany);
            jobScore = itemView.findViewById(R.id.jobScore);
            checkBox = itemView.findViewById(R.id.checkBox);
        }

    }

    // Method to disable checkboxes when two jobs are selected
    public void disableCheckBoxes() {
        areCheckBoxesDisabled = true;
    }

    public void enableCheckBoxes() {
        areCheckBoxesDisabled = false;
    }
}
