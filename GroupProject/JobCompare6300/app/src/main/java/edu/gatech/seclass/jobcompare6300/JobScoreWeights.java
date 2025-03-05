package edu.gatech.seclass.jobcompare6300;

import java.util.Objects;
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
        id = "1";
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        JobScoreWeights weights = (JobScoreWeights) o;

        return salaryWeight == weights.salaryWeight &&
                bonusWeight == weights.bonusWeight &&
                tuitionWeight == weights.tuitionWeight &&
                healthInsuranceWeight == weights.healthInsuranceWeight &&
                employeeDiscountWeight == weights.employeeDiscountWeight &&
                adoptionWeight == weights.adoptionWeight &&
                Objects.equals(id, weights.id);
    }
}