package com.example.weather.service;

import com.example.weather.dto.TemperatureStatsDTO;
import com.example.weather.model.Weather;

import java.time.LocalDate;
import java.util.List;

public interface WeatherService {

    List<Weather> getByDate(LocalDate date);

    List<Weather> getByMonth(int month);

    TemperatureStatsDTO getMonthlyStats(int year, int month);
}