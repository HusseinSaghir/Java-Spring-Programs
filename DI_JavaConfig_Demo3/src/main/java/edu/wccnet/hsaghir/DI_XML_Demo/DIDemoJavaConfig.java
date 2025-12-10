package edu.wccnet.hsaghir.DI_XML_Demo;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("edu.wccnet.hsaghir.DIDemo")
@PropertySource("classpath:college.properties")
public class DIDemoJavaConfig {

}
