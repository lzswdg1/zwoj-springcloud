package com.zw.zwojbackenduserservice;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@MapperScan("com.zw.zwojbackenduserservice.mapper")
@EnableScheduling
@EnableAspectJAutoProxy(proxyTargetClass = true, exposeProxy = true)
@ComponentScan("com.zw")
@EnableDiscoveryClient
@EnableFeignClients(basePackages = {"com.zw.zwojbackendserviceclient.service"})
public class zwojBackendUserServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(zwojBackendUserServiceApplication.class, args);
    }

}
