
# Wi-Fi / Network Stability Monitor (Spring Boot)

## Overview

This application is a **Spring Boot–based network monitoring tool** designed to track **Wi-Fi / internet stability** over time.
It continuously records **connectivity status and latency**, stores the data, and visualizes it using a **live graph UI**.

The primary goal is to **identify network drops, latency spikes, and unstable periods** with clear, time-based evidence.

This solution is **Windows-compatible** and does not require administrator privileges.


## Key Features

* Continuous network monitoring (every 5 seconds)
* Tracks:

  * Connectivity (reachable / unreachable)
  * Latency (milliseconds)
* Automatic data persistence
* Live UI graph with:

  * Latency trend line
  * **Red drop indicators for network failures**
* 2-hour rolling report via REST API
* Lightweight and easy to run locally


## Technology Stack

| Component     | Technology          |
| ------------- | ------------------- |
| Language      | Java 17             |
| Framework     | Spring Boot 3.x     |
| Scheduler     | Spring `@Scheduled` |
| Database      | H2 (file-based)     |
| UI            | HTML + JavaScript   |
| Chart Library | Chart.js            |
| Build Tool    | Maven               |
| OS            | Windows             |

---

## Project Structure

```
wifi-monitor
├── pom.xml
├── README.md
└── src
    └── main
        ├── java
        │   └── com.example.wifimonitor
        │       ├── WifiMonitorApplication.java
        │       ├── controller
        │       │   └── NetworkReportController.java
        │       ├── entity
        │       │   └── NetworkLog.java
        │       ├── repository
        │       │   └── NetworkLogRepository.java
        │       ├── service
        │       │   └── NetworkMonitorService.java
        │       └── util
        │           └── PingUtil.java
        └── resources
            ├── application.yml
            └── static
                └── index.html
```



## How It Works

1. A scheduled task runs every **5 seconds**
2. The application pings a stable public endpoint (e.g., `8.8.8.8`)
3. For each execution, it records:

   * Timestamp
   * Reachability status
   * Latency (if reachable)
4. Data is stored in the database
5. The UI fetches data periodically and updates the graph

---

## Graph Interpretation

### Visual Indicators

| Graph Element | Meaning                    |
| ------------- | -------------------------- |
| Smooth line   | Stable network             |
| Spikes        | High latency               |
| Gaps in line  | Connectivity interruption  |
| **Red dots**  | Network drop (unreachable) |

The red indicators provide **clear visual proof of Wi-Fi instability**.



## Running the Application (Windows)

### Prerequisites

* Java 17 installed
* Maven installed

### Steps

```bash
mvn clean spring-boot:run
```



## Access Points

| Purpose                 | URL                                                                                            |
| ----------------------- | ---------------------------------------------------------------------------------------------- |
| Live UI                 | [http://localhost:8080/index.html](http://localhost:8080/index.html)                           |
| REST API (last 2 hours) | [http://localhost:8080/api/report/last-2-hours](http://localhost:8080/api/report/last-2-hours) |
| H2 Database Console     | [http://localhost:8080/h2-console](http://localhost:8080/h2-console)                           |



## Configuration Notes

* Database is file-based and persists across restarts
* Scheduler interval can be adjusted in `NetworkMonitorService`
* Ping target can be changed in `PingUtil`



## Use Cases

* Diagnosing intermittent Wi-Fi drops
* Providing evidence to ISP or IT teams
* Monitoring home or office network stability
* Identifying latency spikes during calls or meetings



## Limitations

* Does not directly read Wi-Fi signal strength (RSSI)
* Measures network stability indirectly via latency and reachability
* Designed for local monitoring (not cloud deployment)



## Possible Enhancements

* Export data as CSV or Excel
* Export graph as image (PNG)
* WebSocket-based real-time updates
* Separate charts for reachability vs latency
