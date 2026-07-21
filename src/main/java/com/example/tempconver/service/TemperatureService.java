package com.example.tempconver.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.tempconver.exception.InvalidApiKeyException;
import com.example.tempconver.model.TemperatureLog;
import com.example.tempconver.repository.ApiKeyRepository;
import com.example.tempconver.repository.TemperatureRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TemperatureService {

    private final TemperatureRepository temperatureRepository;
    private final ApiKeyRepository apiKeyRepository;

    // Existing conversion logic
    public TemperatureLog convertAndSave(double value, String unit) {

        double result;
        String outputUnit;

        if ("CELSIUS".equalsIgnoreCase(unit)) {

            result = (value * 9 / 5) + 32;
            outputUnit = "FAHRENHEIT";

        } else {

            result = (value - 32) * 5 / 9;
            outputUnit = "CELSIUS";
        }

        TemperatureLog log = new TemperatureLog();

        log.setInputTemperature(value);
        log.setOutputTemperature(result);
        log.setInputUnit(unit);
        log.setOutputUnit(outputUnit);
        log.setTimestamp(LocalDateTime.now().toString());

        return temperatureRepository.save(log);
    }
    public void validateApiKey(String apiKey) {

       System.out.println("API Key received: " + apiKey);

       boolean valid = apiKeyRepository
            .findByKeyValueAndActiveTrue(apiKey)
            .isPresent();

       System.out.println("Valid: " + valid);

       if (!valid) {
        throw new InvalidApiKeyException("Invalid or inactive API Key.");
         }
    }
    // Existing history endpoint
    public List<TemperatureLog> getAllLogs() {
        return temperatureRepository.findAll();
    }

    // -------------------------------
    // Exercise 1 - Business Logic
    // -------------------------------
    public String safetyCheck(double value, String unit) {

        if ("CELSIUS".equalsIgnoreCase(unit)) {

            if (value >= 40) {
                return "Warning: " + value + "°C is dangerously HOT! Stay hydrated.";
            }

            if (value <= 0) {
                return "Warning: " + value + "°C is dangerously COLD!";
            }

        } else if ("FAHRENHEIT".equalsIgnoreCase(unit) || "F".equalsIgnoreCase(unit)) {

            if (value >= 100) {
                return "Warning: " + value + "°F is dangerously HOT! Stay hydrated.";
            }

            if (value <= 32) {
                return "Warning: " + value + "°F is dangerously COLD!";
            }
        }

        return "The temperature is comfortable and safe.";
    }

    // -------------------------------
    // Exercise 2 - Filter History
    // -------------------------------
    public List<TemperatureLog> filterHistory(String unit) {
        return temperatureRepository.findByInputUnitIgnoreCase(unit);
    }

}