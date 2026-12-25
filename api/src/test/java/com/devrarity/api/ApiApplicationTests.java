package com.devrarity.api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

// Spring skips Docker Compose in tests by default, but this test needs the database.
@SpringBootTest(properties = "spring.docker.compose.skip.in-tests=false")
class ApiApplicationTests {
  @Autowired
  WebApplicationContext context;

  @Test
  void returnsTopicsFromTheDatabase() throws Exception {
    var mvc = MockMvcBuilders.webAppContextSetup(context).build();

    mvc.perform(get("/api/topics"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].name").value("JavaScript"));
  }
}