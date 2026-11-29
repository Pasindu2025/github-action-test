package com.example.greengold.model;



import jakarta.persistence.*;

@Entity
public class Employee {
    @Id
    private String id;
    private String name;
    private String nic;

    // Default constructor
    public Employee() {}

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getNic() { return nic; }
    public void setNic(String nic) { this.nic = nic; }

}