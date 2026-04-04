package com.example.cloudconf.conf;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

@RefreshScope
@ConfigurationProperties("test")
public class CloudConfigRefresh {

    private String hellConfig;

}
