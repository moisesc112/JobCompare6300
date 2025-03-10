package edu.gatech.seclass.jobcompare6300;

import android.util.Log;

import java.util.Objects;

public class Job {

    public Job() {

    }
    private String title;
    private String company;

    private String location;
    private String city;
    private String state;
    private String id;
    private int costOfLivingIndex;
    private float salary;
    private float adjustedSalary;
    private float bonus;
    private float adjustedBonus;
    private float tuitionReimbursement;
    private float healthInsurance;
    private float employeeDiscount;
    private float adoptionAssistance;
    private int currentJob;

    // add method to compute job score using comparison settings

    public void setCurrentJob(int currentJob) {
        this.currentJob = currentJob;
    }

    public int getCurrentJob() {
        return currentJob;
    }

    public String getJobTitle() {
        return title;
    }

    public void setJobTitle(String title) {
        this.title = title;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getLocation() {return city + ", " + state;}
    public void setCity(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public int getCostOfLivingIndex() {
        return costOfLivingIndex;
    }

    public void setCostOfLivingIndex(int costOfLivingIndex) {
        this.costOfLivingIndex = costOfLivingIndex;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }
    public float getAdjustedSalary() {
        adjustedSalary = (salary * 100.0f) / (float) costOfLivingIndex;
        return adjustedSalary;
    }

    public float getBonus() {
        return bonus;
    }

    public void setBonus(float bonus) {
        this.bonus = bonus;
    }

    public float getAdjustedBonus() {
        adjustedBonus = (bonus * 100.0f) / (float) costOfLivingIndex;
        return adjustedBonus;
    }

    public float getTuitionReimbursement() {
        return tuitionReimbursement;
    }

    public void setTuitionReimbursement(float tuitionReimbursement) {
        this.tuitionReimbursement = tuitionReimbursement;
    }

    public float getHealthInsurance() {
        return healthInsurance;
    }

    public void setHealthInsurance(float healthInsurance) {
        this.healthInsurance = healthInsurance;
    }

    public float getEmployeeDiscount() {
        return employeeDiscount;
    }

    public void setEmployeeDiscount(float employeeDiscount) {
        this.employeeDiscount = employeeDiscount;
    }

    public float getAdoptionAssistance() {
        return adoptionAssistance;
    }

    public void setAdoptionAssistance(float adoptionAssistance) {
        this.adoptionAssistance = adoptionAssistance;
    }

    public float computeJobScore(JobScoreWeights weights) {

        float jobScore = 0;
        float adjustedSalary = getAdjustedSalary();
        float adjustedBonus = getAdjustedBonus();

        // Compute the weighted sum of all factors
        jobScore += (weights.getSalaryWeight() / 9.0f) * adjustedSalary;           // AYS
        jobScore += (weights.getBonusWeight() / 9.0f) * adjustedBonus;            // AYB
        jobScore += (weights.getTuitionWeight() / 9.0f) * tuitionReimbursement;     // TR
        jobScore += (weights.getHealthInsuranceWeight() / 9.0f) * healthInsurance;          // HI
        jobScore += (weights.getEmployeeDiscountWeight() / 9.0f) * employeeDiscount;         // EPSD
        jobScore += (weights.getAdoptionWeight() / 9.0f) * (adoptionAssistance / 5.0f); // CAA, assuming expressed as a lump sum available over 5 years

        return jobScore;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Job job = (Job) o;
        return costOfLivingIndex == job.costOfLivingIndex &&
                Float.compare(job.salary, salary) == 0 &&
                Float.compare(job.bonus, bonus) == 0 &&
                Float.compare(job.tuitionReimbursement, tuitionReimbursement) == 0 &&
                Float.compare(job.healthInsurance, healthInsurance) == 0 &&
                Float.compare(job.employeeDiscount, employeeDiscount) == 0 &&
                Float.compare(job.adoptionAssistance, adoptionAssistance) == 0 &&
                Objects.equals(title, job.title) &&
                Objects.equals(company, job.company) &&
                Objects.equals(city, job.city) &&
                Objects.equals(state, job.state);
    }
}
