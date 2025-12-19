package com.main.practice.bootms01loadbalancerclient.consumer;


import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
@RequiredArgsConstructor
public class LoadBalancerConsumer {
    private final LoadBalancerClient loadBalancerClient;
    private final RestTemplate restTemplate;

    public String invokeWishMsg(){
        //less load instance choose automatically
        ServiceInstance serviceInstance = loadBalancerClient.choose("BootMS01-DiscoveryClientProducer");

        String endpoint_url = serviceInstance.getUri()+"/wish-api/display";

        ResponseEntity<String> response = restTemplate.getForEntity(endpoint_url, String.class);

        return response.getBody();



    }


}
