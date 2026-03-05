package com.jeiyuen.kotobakuji.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.jeiyuen.kotobakuji.service.TopicService;

@Service
public class TopicServiceImpl implements TopicService {

    private final List<String> topics = new ArrayList<>();

    @Override
    public List<String> getAll() {
        return topics;
    }

    @Override
    public void setTopics(List<String> initialTopics) {
        topics.clear();
        topics.addAll(initialTopics);
    }

    @Override
    public String generateTopic() {
        if (topics.isEmpty())
            return "No topics available";
        return topics.get(new Random().nextInt(topics.size()));
    }

    @Override
    public List<String> createNewTopic(String newTopic) {
        topics.add(newTopic);
        return topics;
    }

}
