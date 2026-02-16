package com.example.nftdropsimulator;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NftDropSimulatorApplication {


    public static void main(String[] args) {
        Dotenv dotenv = Dotenv.configure().load();
        dotenv.entries().forEach(e -> System.setProperty(e.getKey(), e.getValue()));

        System.out.println("Port: "+System.getProperty("PORT"));

        SpringApplication.run(NftDropSimulatorApplication.class, args);
        System.out.println("Base URL: "+ System.getProperty("baseURL"));
    }

}
