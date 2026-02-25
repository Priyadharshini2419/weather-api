package com.example.weather.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TemperatureStatsDTO {

    public TemperatureStatsDTO(Double max, Double min, Double avg) {

	}
	private Double maxTemperature;
    private Double minTemperature;
    private Double averageTemperature;
}