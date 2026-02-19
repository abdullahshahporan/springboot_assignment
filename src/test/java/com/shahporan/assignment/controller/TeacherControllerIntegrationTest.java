package com.shahporan.assignment.controller;

import com.shahporan.assignment.model.Teacher;
import com.shahporan.assignment.repository.TeacherRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TeacherControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void testListStudentsEndpoint() throws Exception {
        mockMvc.perform(get("/teacher/students"))
                .andExpect(status().isOk());
    }
}

