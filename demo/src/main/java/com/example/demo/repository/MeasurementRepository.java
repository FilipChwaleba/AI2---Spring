package com.example.demo.repository;

import com.example.demo.entity.Location;
import com.example.demo.entity.Measurement;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.time.LocalDate;

@RepositoryRestResource(
        path = "measurements",
        collectionResourceRel = "measurements"
)
public interface MeasurementRepository
        extends JpaRepository<Measurement, Long> {

    Page<Measurement> findByDateGreaterThanEqualAndLocation(
            @Param("date")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date,

            @Param("location")
            Location location,

            Pageable pageable
    );
}