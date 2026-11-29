package com.example.greengold.repository;

import com.example.greengold.model.DailyCollection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List; // Idu kaddaya
import java.time.LocalDate; // Idu kaddaya

public interface CollectionRepository extends JpaRepository<DailyCollection, Long> {
    List<DailyCollection> findByDate(String date);

    @Query("SELECT dc FROM DailyCollection dc LEFT JOIN FETCH dc.employee WHERE dc.date = :date")
    List<DailyCollection> findByDateWithEmployee(@Param("date") String date);
}