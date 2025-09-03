# spring-cloud-demo

一个小 demo 用来学习 Spring Boot + Spring Cloud 开发分布式微服务。

## 技术栈

- [X] 服务注册和服务发现：Spring Cloud Eureka 
- [X] 客户端负载均衡：Spring Cloud LoadBalancer
- [X] 服务调用：RestClient + LoadBalancer
- [X] 数据库持久层: Spring Data JPA
- [X] 数据库：H2
- [X] 数据库连接池：HikariCP
- [ ] 服务监控：Actuator
- [ ] 配置管理：Spring Cloud Config
- [ ] 服务熔断、降级：Spring Cloud CircuitBreaker
- [ ] 服务网关：Spring Cloud Gateway
- [ ] 异步消息：Spring Cloud Stream
- [ ] 消息队列：Kafka

## 服务列表

- eureka-server, 端口：8761
- service-provider, 端口：8081
- service-consumer, 端口：8082

## 调用关系

```mermaid
graph TD
    subgraph Spring Cloud Demo
        EurekaServer[Eureka Server/eureka-server]
        ServiceProvider[Service Provider/service-provider]
        ServiceConsumer[Service Consumer/service-consumer]
    end

    EurekaServer -->|Service Registration| ServiceProvider
    EurekaServer -->|Service Registration| ServiceConsumer
    ServiceConsumer -->|Service Discovery & Invocation| ServiceProvider
    EurekaServer -->|Heartbeat Monitoring| ServiceProvider
    EurekaServer -->|Heartbeat Monitoring| ServiceConsumer
```
