package SykehusOversiktsSystem;

import SykehusOversiktsSystem.Tools.TestData;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SykehusOversiktsSystem {
    public static void main(String[] args) {
        SpringApplication.run(SykehusOversiktsSystem.class, args);
    }

    @Bean
    public CommandLineRunner initializeTestData(TestData testData) {
        return args -> testData.generateTestData();
    }
}
