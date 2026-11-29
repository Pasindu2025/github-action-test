package com.example.greengold.controller;

import com.example.greengold.repository.EmployeeRepository; // Meka add karanna
import java.time.LocalDate; // LocalDate walata meka ona
import org.springframework.beans.factory.annotation.Autowired; // Meka add karanna

import com.example.greengold.model.DailyCollection;
import com.example.greengold.repository.CollectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.http.ResponseEntity; // Meka add karanna

@RestController
@RequestMapping("/api/collection")
@CrossOrigin(origins = "http://localhost:3000", methods = { RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE,
        RequestMethod.PUT })
public class CollectionController {
    @Autowired
    private CollectionRepository repository;
    @Autowired
    private EmployeeRepository employeeRepository; // Meka add karanna

    @GetMapping
    public List<DailyCollection> getAll() {
        return repository.findAll();
    }

    @GetMapping("/report/{date}")

    public List<DailyCollection> getDailyReport(@PathVariable String date) {
        // 1. URL eke ena hyphens (-) slash (/) walata wenas karannai,
        // nathnam database format eka (e.g. YYYY-MM-DD) ekka match karanna.
        String actualDate = date.replace("-", "/");

        // 2. Employee data eagerly load karanawa mehema findByDateWithEmployee use
        // karanna
        return repository.findByDateWithEmployee(actualDate);
    }

    @PostMapping
    public DailyCollection create(@RequestBody DailyCollection collection) {
        return repository.save(collection);
    }

    @GetMapping("/total-weight")
    public Double getTotalWeight() {
        return repository.findAll().stream()
                .mapToDouble(DailyCollection::getWeight)
                .sum();
    }

    // Delete karanna
    // Oya delete eke Mapping eka mehema thiyenna ona
    @DeleteMapping("/{id}")
    public void deleteCollection(@PathVariable Long id) {
        repository.deleteById(id);
    }

    // Update karanna
    @PutMapping("/{id}")
    public DailyCollection updateCollection(@PathVariable Long id, @RequestBody DailyCollection collection) {
        collection.setId(id);
        return repository.save(collection);
    }

    // CollectionController.java
    // CollectionController.java
    @PostMapping("/save")
    public ResponseEntity<?> saveCollection(@RequestBody DailyCollection collection) {
        // 1. Me ID eka Employee table eke thiyanawada kiyala balanna
        if (!employeeRepository.existsById(collection.getEmpId())) {
            return ResponseEntity.badRequest().body("Error: Me ID ekata adala Employee kenek register wela na!");
        }

        // 2. Employee object eka load karanawa
        var employee = employeeRepository.findById(collection.getEmpId());
        if (employee.isPresent()) {
            collection.setEmployee(employee.get());
        }

        // 3. ID eka thiyanawa nam witharak save karanna
        collection.setCollectionDate(LocalDate.now());
        return ResponseEntity.ok(repository.save(collection));
    }

    // CollectionController.java
    @GetMapping("/total/{empId}")
    public Double getTotalWeight(@PathVariable String empId) {
        List<DailyCollection> collections = repository.findAll();

        // Null checks dammama error eka nathi wenawa
        return collections.stream()
                .filter(c -> c.getEmpId() != null && c.getEmpId().trim().equals(empId.trim()))
                .mapToDouble(DailyCollection::getWeight)
                .sum();
    }

    // CollectionController.java
    @GetMapping("/salary/{empId}")
    public Double getMonthlySalary(@PathVariable String empId) {
        LocalDate start = LocalDate.now().withDayOfMonth(1); // Maase mul date eka
        LocalDate end = LocalDate.now(); // Ada date eka

        List<DailyCollection> collections = repository.findByDate(empId);

        return collections.stream()
                .mapToDouble(DailyCollection::getWeight)
                .sum();
    }
}