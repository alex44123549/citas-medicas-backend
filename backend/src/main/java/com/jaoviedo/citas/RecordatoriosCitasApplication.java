package com.jaoviedo.citas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@SpringBootApplication
@EnableWebMvc
public class RecordatoriosCitasApplication {

    public static void main(String[] args) {
        SpringApplication.run(RecordatoriosCitasApplication.class, args);
    }
}

