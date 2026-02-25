package com.example.weather.service;

import com.example.weather.dto.TemperatureStatsDTO;
import com.example.weather.model.Weather;
import com.example.weather.repository.WeatherRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class WeatherServiceImpl implements WeatherService {

    private final WeatherRepository repository;

    public WeatherServiceImpl(WeatherRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Weather> getByDate(LocalDate date) {
        return repository.findByDate(date);
    }

    @Override
    public List<Weather> getByMonth(int month) {
        return repository.findByMonth(month);
    }

    @Override
    public TemperatureStatsDTO getMonthlyStats(int year, int month) {

        Object[] result = repository.getMonthlyTemperatureStats(year, month);

        Double max = (Double) result[0];
        Double min = (Double) result[1];
        Double avg = (Double) result[2];

        return new TemperatureStatsDTO(max, min, avg);
    }
}