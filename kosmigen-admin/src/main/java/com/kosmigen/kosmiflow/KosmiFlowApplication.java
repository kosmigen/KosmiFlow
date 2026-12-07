package com.kosmigen.kosmiflow;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@EnableAspectJAutoProxy(exposeProxy = true)
@EnableAsync
@MapperScan("com.kosmigen.kosmiflow.**.mapper")
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class KosmiFlowApplication {
    public static void main(String[] args) {
        SpringApplication.run(KosmiFlowApplication.class, args);
    }
}
