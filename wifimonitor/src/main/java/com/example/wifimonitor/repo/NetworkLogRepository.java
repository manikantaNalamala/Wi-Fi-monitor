package com.example.wifimonitor.repo;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.wifimonitor.model.NetworkLog;

@Repository
public interface NetworkLogRepository extends JpaRepository<NetworkLog, Long> {
    List<NetworkLog> findByTimestampBetween(LocalDateTime from, LocalDateTime to);

}
