package com.example.wifimonitor.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.wifimonitor.model.NetworkLog;
import com.example.wifimonitor.repo.NetworkLogRepository;

@RestController
@RequestMapping("/api/report")
public class NetworkReportController {

    private final NetworkLogRepository repository;

    public NetworkReportController(NetworkLogRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/last-2-hours")
    public List<NetworkLog> lastTwoHours() {
        return repository.findByTimestampBetween(
                LocalDateTime.now().minusHours(2),
                LocalDateTime.now());
    }
}
