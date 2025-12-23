package com.childrengreens.demo.config;

import io.etcd.jetcd.Client;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("etcd")
public class EtcdConfig {
    @Bean(destroyMethod = "close")
    public Client etcdClient() {
        return Client.builder().endpoints("http://127.0.0.1:2379").build();
    }
}
