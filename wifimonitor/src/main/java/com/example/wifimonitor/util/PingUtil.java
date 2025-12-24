package com.example.wifimonitor.util;

import java.net.InetAddress;

public class PingUtil {

    public static Long ping(String host, int timeoutMs) {
        try {
            long start = System.currentTimeMillis();
            boolean reachable = InetAddress.getByName(host).isReachable(timeoutMs);
            return reachable
                    ? (System.currentTimeMillis() - start)
                    : null;
        } catch (Exception e) {
            return null;
        }
    }
}
