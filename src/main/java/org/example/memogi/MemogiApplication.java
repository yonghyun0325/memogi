package org.example.memogi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class MemogiApplication {

    public static void main(String[] args) {
        SpringApplication.run(MemogiApplication.class, args);
    }

}
