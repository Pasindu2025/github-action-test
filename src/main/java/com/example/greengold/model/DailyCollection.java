package com.example.greengold.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class DailyCollection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Me field eka link ekata (Foreign Key) use karana nisa, insert/update disable karanna
    @Column(name = "emp_id", insertable = false, updatable = false)
    private String empId;

    @ManyToOne
    @JoinColumn(name = "emp_id")
    private Employee employee;

    private double weight;
    private String date;

    private Double fertilizerDeduction;
    private Double teaLeafValue;
    private Double arrears;
    private Double loanDeduction;
    private Double transportFee;
    private LocalDate collectionDate;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    // Meka change karanna: Employee object eken ID eka ganna widihata
    public String getEmpId() {
        if (employee != null) {
            return employee.getId(); // (Employee ID eka String da Long da kiyala balanna. Long nam String.valueOf() danna)
        }
        return empId;
    }

    public void setEmpId(String empId) { this.empId = empId; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public LocalDate getCollectionDate() { return collectionDate; }
    public void setCollectionDate(LocalDate collectionDate) { this.collectionDate = collectionDate; }

    public Double getFertilizerDeduction() { return fertilizerDeduction; }
    public void setFertilizerDeduction(Double fertilizerDeduction) { this.fertilizerDeduction = fertilizerDeduction; }

    public Double getTeaLeafValue() { return teaLeafValue; }
    public void setTeaLeafValue(Double teaLeafValue) { this.teaLeafValue = teaLeafValue; }

    public Double getArrears() { return arrears; }
    public void setArrears(Double arrears) { this.arrears = arrears; }

    public Double getLoanDeduction() { return loanDeduction; }
    public void setLoanDeduction(Double loanDeduction) { this.loanDeduction = loanDeduction; }

    public Double getTransportFee() { return transportFee; }
    public void setTransportFee(Double transportFee) { this.transportFee = transportFee; }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Employee getEmployee() {
        return employee;
    }
}