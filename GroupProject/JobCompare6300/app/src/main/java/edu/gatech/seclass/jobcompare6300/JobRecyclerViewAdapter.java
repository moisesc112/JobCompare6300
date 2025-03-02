package edu.gatech.seclass.jobcompare6300;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class JobRecyclerViewAdapter extends RecyclerView.Adapter<JobRecyclerViewAdapter.JobViewHolder> {
    private List<Job> jobList;
    private OnJobSelectedListener onJobSelectedListener;

    public JobRecyclerViewAdapter(List<Job> jobList, OnJobSelectedListener listener) {
        this.jobList = jobList;
        this.onJobSelectedListener = listener;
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
        holder.jobTitle.setText(job.getJobTitle());
        holder.jobCompany.setText(job.getCompany());

        holder.checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            onJobSelectedListener.onJobSelected(job, isChecked);
        });


    }

    @Override
    public int getItemCount() {
        return jobList.size();
    }

    public static class JobViewHolder extends RecyclerView.ViewHolder {
        TextView jobTitle;
        TextView jobCompany;
        CheckBox checkBox;

        JobViewHolder(View itemView){
            super(itemView);
            jobTitle = itemView.findViewById(R.id.jobTitle);
            jobCompany = itemView.findViewById(R.id.jobCompany);
            checkBox = itemView.findViewById(R.id.checkBox);
        }

    }

}
