package com.jeiyuen.kotobakuji;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.jeiyuen.kotobakuji.service.TopicService;

@SpringBootApplication
public class KotobakujiApplication {

    public static void main(String[] args) {
        SpringApplication.run(KotobakujiApplication.class, args);
    }

    @Bean
    CommandLineRunner seedTopics(TopicService topicService) {
        return args -> topicService.setTopics(List.of("topic1", "topic2", "topic3"));
    }

}
