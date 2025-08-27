package com.exemple.customer.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix="global.params")


public record globalconfig(int p1 , int p2) {

}
