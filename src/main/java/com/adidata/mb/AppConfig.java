package com.adidata.mb;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("com.adidata.mb.dao")
public class AppConfig {
}
