package com.example.tempconver.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.tempconver.model.TemperatureLog;
import com.example.tempconver.service.TemperatureService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/temperatures")
@RequiredArgsConstructor
public class TemperatureController {

    private final TemperatureService temperatureService;

    // Existing endpoint
    @PostMapping("/convert")
    public TemperatureLog convertTemperature(
            @RequestHeader("X-API-KEY") String apiKey,
            @RequestParam double value,
            @RequestParam String unit) {

        if (!apiKey.equals("EXPIRED-HACKER-KEY-999")) {
        throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Invalid API Key"
        );
    }

        
        return temperatureService.convertAndSave(value, unit);
    }

    // Existing endpoint
    @GetMapping("/history")
    public List<TemperatureLog> getAll() {
        return temperatureService.getAllLogs();
    }

    // -------------------------------
    // Exercise 1 - Safety Check
    // -------------------------------
    @GetMapping("/safety-check")
    public String safetyCheck(
            @RequestParam double value,
            @RequestParam String unit) {

        return temperatureService.safetyCheck(value, unit);
    }

    // Temporary test endpoint
    @GetMapping("/test")
    public String test() {
        return "Working";
    }

    // -------------------------------
    // Exercise 2 - Filter History
    // -------------------------------
    @GetMapping("/history/filter")
    public List<TemperatureLog> filterHistory(
            @RequestParam String unit) {

        return temperatureService.filterHistory(unit);
    }

    @GetMapping("/")
    public String home(){

        return "Temperature API is running";

    }

}