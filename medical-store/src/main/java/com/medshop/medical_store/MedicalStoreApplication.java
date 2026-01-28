package com.medshop.medical_store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class MedicalStoreApplication {
    private static final Logger logger = LoggerFactory.getLogger(MedicalStoreApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(MedicalStoreApplication.class, args);
        logger.info("Аптека успешно запущена и готова к работе!");
    }
}