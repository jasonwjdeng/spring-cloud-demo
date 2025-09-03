package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@EnableDiscoveryClient
@SpringBootApplication
@RestController
public class ServiceConsumerMain {

  @Bean
  public RestClient restClient() {
    return RestClient.create();
  }

  @GetMapping("/")
  public String hello() {
    return "hello consumer";
  }

  public static void main(String[] args) {
    SpringApplication.run(ServiceConsumerMain.class, args);
  }
}
