package edu.gatech.seclass.jobcompare6300;

public class ComparisonSettings {

    private Integer salaryWeight;
    private Integer bonusWeight;
    private Integer tuitionReimbursementWeight;
    private Integer healthInsuranceWeight;
    private Integer employeeDiscountWeight;
    private Integer adoptionAssistanceWeight;

    public ComparisonSettings() {
        this.salaryWeight = 1;
        this.bonusWeight = 1;
        this.tuitionReimbursementWeight = 1;
        this.healthInsuranceWeight = 1;
        this.employeeDiscountWeight = 1;
        this.adoptionAssistanceWeight = 1;
    }
    public void setSalaryWeight(Integer salaryWeight) {
        this.salaryWeight = salaryWeight;
    }

    public Integer getSalaryWeight() {
        return salaryWeight;
    }

    public void getBonusWeight(Integer bonusWeight) {
        this.bonusWeight = bonusWeight;
    }

    public Integer getBonusWeight() {
        return bonusWeight;
    }

    public void setTuitionReimbursementWeight(Integer tuitionReimbursementWeight) {
        this.tuitionReimbursementWeight = tuitionReimbursementWeight;
    }

    public Integer getTuitionReimbursementWeight() {
        return tuitionReimbursementWeight;
    }

    public void setHealthInsuranceWeight(Integer healthInsuranceWeight) {
        this.healthInsuranceWeight = healthInsuranceWeight;
    }

    public Integer getHealthInsuranceWeight() {
        return healthInsuranceWeight;
    }

    public void setEmployeeDiscountWeight(Integer employeeDiscountWeight) {
        this.employeeDiscountWeight = employeeDiscountWeight;
    }

    public Integer getEmployeeDiscountWeight() {
        return employeeDiscountWeight;
    }

    public void setAdoptionAssistanceWeight(Integer adoptionAssistanceWeight) {
        this.adoptionAssistanceWeight = adoptionAssistanceWeight;
    }

    public Integer getAdoptionAssistanceWeight() {
        return adoptionAssistanceWeight;
    }

}
