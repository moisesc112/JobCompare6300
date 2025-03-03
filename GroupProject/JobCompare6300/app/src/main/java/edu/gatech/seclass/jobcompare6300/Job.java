package edu.gatech.seclass.jobcompare6300;

public class Job {

    public Job() {

    }
    private String title;
    private String company;
    private String city;
    private String state;
    private String id;
    private int costOfLivingIndex;
    private float salary;
    private float bonus;
    private float tuitionReimbursement;
    private float healthInsurance;
    private float employeeDiscount;
    private float adoptionAssistance;
    private int currentJob;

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

    public float getBonus() {
        return bonus;
    }

    public void setBonus(float bonus) {
        this.bonus = bonus;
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
}
