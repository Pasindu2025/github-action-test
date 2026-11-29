package com.example.greengold.repository;



import com.example.greengold.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, String> {
    // existsByEmpId wenuwata meka danna
    // boolean existsByEmpId(String empId); // Meka delete karanna
}