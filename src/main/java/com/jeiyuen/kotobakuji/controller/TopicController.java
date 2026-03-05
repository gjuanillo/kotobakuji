package com.jeiyuen.kotobakuji.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jeiyuen.kotobakuji.service.TopicService;

@RestController
@RequestMapping("/api/topics")
public class TopicController {

    TopicService topicService;

    public TopicController(TopicService topicService) {
        this.topicService = topicService;
    }

    // ALL TOPICS
    @GetMapping("/listtopic")
    public List<String> getAllTopics() {

        return topicService.getAll();
    }

    // GET RANDOM TOPIC
    @GetMapping("/generatetopic")
    public String generateTopic() {
        return topicService.generateTopic();
    }

    // ADD TOPIC
    @PostMapping
    public List<String> postTopic(@RequestBody String newTopic) {
        return topicService.createNewTopic(newTopic);
    }

}
