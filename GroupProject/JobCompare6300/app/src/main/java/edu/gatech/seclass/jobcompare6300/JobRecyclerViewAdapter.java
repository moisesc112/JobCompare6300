package edu.gatech.seclass.jobcompare6300;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class JobRecyclerViewAdapter extends RecyclerView.Adapter<JobRecyclerViewAdapter.JobViewHolder> {
    private List<Job> jobList;
    private OnJobSelectedListener onJobSelectedListener;
    private boolean areCheckBoxesDisabled = false; // flag to disable checkboxes
    private JobScoreWeights jobScoreWeights;
    private List<Job> selectedJobs = new ArrayList<>(); // Track selected jobs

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
    public void onBindViewHolder(@NonNull JobViewHolder holder, int position) {
        Job job = jobList.get(position);

        // Set job title, mark current job
        if (job.getCurrentJob() != 1) {
            holder.jobTitle.setText(job.getJobTitle());
        } else {
            holder.jobTitle.setText("Current Job: " + job.getJobTitle());
        }
        holder.jobCompany.setText(job.getCompany());
        holder.jobScore.setText("Score: " + String.format("%.2f", job.computeJobScore(jobScoreWeights)));

        // Ensure checkbox state is correct
        holder.checkBox.setOnCheckedChangeListener(null); // Prevent unintended triggers
        holder.checkBox.setChecked(selectedJobs.contains(job));

        holder.checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                if (selectedJobs.size() < 2) {
                    selectedJobs.add(job);
                    onJobSelectedListener.onJobSelected(job, true);
                } else {
                    buttonView.setChecked(false); // Prevent more than 2 selections
                }
            } else {
                // Prevent unchecking if exactly 2 jobs are selected
                if (selectedJobs.size() == 2) {
                    buttonView.setChecked(true);
                } else {
                    selectedJobs.remove(job);
                    onJobSelectedListener.onJobSelected(job, false);
                }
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

        JobViewHolder(View itemView) {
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
        notifyDataSetChanged();
    }

    public void enableCheckBoxes() {
        areCheckBoxesDisabled = false;
        notifyDataSetChanged();
    }
}