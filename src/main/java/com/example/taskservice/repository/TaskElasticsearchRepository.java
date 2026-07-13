package com.example.taskservice.repository;

import com.example.taskservice.model.TaskDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface TaskElasticsearchRepository
        extends ElasticsearchRepository<TaskDocument, String> {
}