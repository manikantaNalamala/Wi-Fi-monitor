package com.example.wifimonitor.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.example.wifimonitor.model.NetworkLog;
import com.example.wifimonitor.repo.NetworkLogRepository;
import com.example.wifimonitor.util.PingUtil;

@Service
public class NetworkMonitorService {

    @Autowired
    private NetworkLogRepository networkLogRepository;

    @Scheduled(fixedRate = 5000)
    public void monitor() {
        Long latency = PingUtil.ping("8.8.8.8", 3000);

        NetworkLog log = new NetworkLog();
        log.setTimestamp(LocalDateTime.now());
        log.setReachable(latency != null);
        log.setLatencyMs(latency);

        networkLogRepository.save(log);
    }
}
