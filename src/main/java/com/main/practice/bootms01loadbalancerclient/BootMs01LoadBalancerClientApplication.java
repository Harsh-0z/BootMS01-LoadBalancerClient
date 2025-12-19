package com.main.practice.bootms01loadbalancerclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class BootMs01LoadBalancerClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(BootMs01LoadBalancerClientApplication.class, args);
    }

}
