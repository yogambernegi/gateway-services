package com.example.user_service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.net.InetAddress;

@Component
public class EurekaStartupLogger implements CommandLineRunner {

    @Value("${eureka.instance.hostname:NOT SET}")
    private String hostname;

    @Value("${eureka.instance.prefer-ip-address:false}")
    private boolean preferIp;

    @Value("${server.port}")
    private String port;

    @Value("${spring.application.name}")
    private String appName;

    @Override
    public void run(String... args) {
        System.out.println("\n=== Eureka Registration Debug Info ===");

        try {
            String actualHost = InetAddress.getLocalHost().getHostName();
            String actualIp = InetAddress.getLocalHost().getHostAddress();

            System.out.println("Application Name : " + appName);
            System.out.println("Server Port      : " + port);
            System.out.println("Eureka Hostname  : " + hostname);
            System.out.println("Prefer IP Addr   : " + preferIp);
            System.out.println("Resolved Hostname: " + actualHost);
            System.out.println("Resolved IP Addr : " + actualIp);

            String registeredWith = preferIp ? actualIp : hostname;
            System.out.println("Eureka Registration Address → http://" + registeredWith + ":" + port);
        } catch (Exception e) {
            System.out.println("Error fetching IP/hostname: " + e.getMessage());
        }

        System.out.println("======================================\n");
    }
}
