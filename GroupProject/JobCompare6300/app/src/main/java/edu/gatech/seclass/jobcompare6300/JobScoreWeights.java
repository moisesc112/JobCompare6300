package edu.gatech.seclass.jobcompare6300;

import java.util.UUID;
public class JobScoreWeights {
    private int salaryWeight;
    private int bonusWeight;
    private int tuitionWeight;
    private int healthInsuranceWeight;
    private int employeeDiscountWeight;
    private int adoptionWeight;

    private String id;

    public JobScoreWeights() {
        id = UUID.randomUUID().toString();
        salaryWeight = 1;
        bonusWeight = 1;
        tuitionWeight = 1;
        healthInsuranceWeight = 1;
        employeeDiscountWeight = 1;
        adoptionWeight = 1;
    }

    public String getId() {
        return id;

    }

    public void setId(String id) {
        this.id = id;
    }

    public int getSalaryWeight() {
        return salaryWeight;
    }

    public void setSalaryWeight(int salaryWeight) {
        this.salaryWeight = salaryWeight;
    }

    public int getBonusWeight() {
        return bonusWeight;
    }

    public void setBonusWeight(int bonusWeight) {
        this.bonusWeight = bonusWeight;
    }

    public int getTuitionWeight() {
        return tuitionWeight;
    }

    public void setTuitionWeight(int tuitionWeight) {
        this.tuitionWeight = tuitionWeight;
    }

    public int getHealthInsuranceWeight() {
        return healthInsuranceWeight;
    }

    public void setHealthInsuranceWeight(int healthInsuranceWeight) {
        this.healthInsuranceWeight = healthInsuranceWeight;
    }

    public int getEmployeeDiscountWeight() {
        return employeeDiscountWeight;
    }

    public void setEmployeeDiscountWeight(int employeeDiscountWeight) {
        this.employeeDiscountWeight = employeeDiscountWeight;
    }

    public int getAdoptionWeight() {
        return adoptionWeight;
    }

    public void setAdoptionWeight(int adoptionWeight) {
        this.adoptionWeight = adoptionWeight;
    }
}