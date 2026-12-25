package com.devrarity.api;

import java.util.List;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class TopicController {
  record Topic(long id, String name) {}

  private final JdbcClient jdbc;

  TopicController(JdbcClient jdbc) {
    this.jdbc = jdbc;
  }

  @GetMapping("/api/topics")
  List<Topic> topics() {
    return jdbc.sql("SELECT id, name FROM topic ORDER BY id")
        .query(Topic.class).list();
  }
}