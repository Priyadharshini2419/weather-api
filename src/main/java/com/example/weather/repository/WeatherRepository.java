package com.example.weather.repository;

import com.example.weather.model.Weather;
import com.example.weather.dto.TemperatureStatsDTO;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface WeatherRepository extends JpaRepository<Weather, Long> {

    // Find by exact date
    List<Weather> findByDate(LocalDate date);

    // Find by month
    @Query("SELECT w FROM Weather w WHERE MONTH(w.date) = :month")
    List<Weather> findByMonth(@Param("month") int month);

    // Monthly statistics (CUSTOM QUERY)
    @Query("""
           SELECT new com.example.weather.dto.TemperatureStatsDTO(
               AVG(w.temperature),
               MAX(w.temperature),
               MIN(w.temperature)
           )
           FROM Weather w
           WHERE YEAR(w.date) = :year
           AND MONTH(w.date) = :month
           """)
    TemperatureStatsDTO getMonthlyTemperatureStats(
            @Param("year") int year,
            @Param("month") int month);
}