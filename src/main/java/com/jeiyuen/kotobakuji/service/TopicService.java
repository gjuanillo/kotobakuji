package com.jeiyuen.kotobakuji.service;

import java.util.List;

public interface TopicService {

    // Get All Topics
    List<String> getAll();

    // Initialize Temp Data
    void setTopics(List<String> of);

    // Add New Topic
    String generateTopic();

    List<String> createNewTopic(String newTopic);

}
