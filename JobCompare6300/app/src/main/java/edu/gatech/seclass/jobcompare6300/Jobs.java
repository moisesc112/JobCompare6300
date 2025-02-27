package edu.gatech.seclass.jobcompare6300;

public class Jobs {

    public Jobs() {

    }
    private String title;
    private String company;
    private String location;
    private int costOfLivingIndex;
    private float salary;
    private float adjustedSalary;
    private float bonus;
    private float adjustedBonus;
    private float tuitionReimbursement;
    private float healthInsurance;
    private float employeeDiscount;
    private float adoptionAssistance;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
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
        return adjustedSalary;
    }

    public void setAdjustedSalary(float adjustedSalary) {
        this.adjustedSalary = adjustedSalary;
    }

    public float getBonus() {
        return bonus;
    }

    public void setBonus(float bonus) {
        this.bonus = bonus;
    }

    public float getAdjustedBonus() {
        return adjustedBonus;
    }

    public void setAdjustedBonus(float adjustedBonus) {
        this.adjustedBonus = adjustedBonus;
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
