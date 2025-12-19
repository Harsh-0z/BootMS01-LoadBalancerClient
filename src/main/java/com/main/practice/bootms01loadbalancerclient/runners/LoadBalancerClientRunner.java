package com.main.practice.bootms01loadbalancerclient.runners;


import com.main.practice.bootms01loadbalancerclient.consumer.LoadBalancerConsumer;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoadBalancerClientRunner implements CommandLineRunner {

    private final LoadBalancerConsumer loadBalancerConsumer;
    @Override
    public void run(String... args) throws Exception {
        //automatically the instance that have the less load will be picked up
        String output = loadBalancerConsumer.invokeWishMsg();
        System.out.println(output);


    }
}
