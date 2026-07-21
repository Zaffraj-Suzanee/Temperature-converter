package com.example.tempconver.repository;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.tempconver.model.TemperatureLog;

public interface TemperatureRepository extends MongoRepository<TemperatureLog, String> {

    List<TemperatureLog> findByInputUnitIgnoreCase(String inputUnit);

}