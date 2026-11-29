package com.example.greengold.controller;

import com.example.greengold.model.Employee;
import com.example.greengold.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:3000")
public class EmployeeController {

    @Autowired
    private EmployeeRepository repository; // Oyage variable name eka repository kiyala thiyenne

    @GetMapping
    public List<Employee> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEmployeeById(@PathVariable String id) {
        var employee = repository.findById(id);
        if (employee.isPresent()) {
            return ResponseEntity.ok(employee.get());
        }
        return ResponseEntity.status(404).body("Employee not found");
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        repository.deleteById(id);
    }

    @GetMapping("/count")
    public long getEmployeeCount() {
        return repository.count();
    }

    // Meka thamai oya illapu duplicate ID check karana method eka
    @PostMapping
    public ResponseEntity<?> saveEmployee(@RequestBody Employee employee) {
        // employee.getId() eken thama ID eka enne
        if (repository.existsById(employee.getId())) {
            return ResponseEntity.status(409).body("Error: Me ID eka already thiyanawa!");
        }
        return ResponseEntity.ok(repository.save(employee));
    }
}
