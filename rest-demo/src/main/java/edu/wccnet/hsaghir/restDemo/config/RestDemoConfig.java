package edu.wccnet.hsaghir.restDemo.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Configuration
@EnableWebMvc
@ComponentScan("edu.wccnet.hsaghir.restDemo")
public class RestDemoConfig {

}
