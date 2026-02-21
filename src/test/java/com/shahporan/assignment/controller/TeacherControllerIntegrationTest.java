package com.shahporan.assignment.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

// Integration Test: Boots full Spring context, tests HTTP endpoints with security
@SpringBootTest
@AutoConfigureMockMvc
class TeacherControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser(username = "teacher1", roles = "TEACHER")
    void testListStudentsEndpoint() throws Exception {
        mockMvc.perform(get("/teacher/students"))
                .andExpect(status().isOk())
                .andExpect(view().name("teacher/students"));
    }

    @Test
    @WithMockUser(username = "teacher1", roles = "TEACHER")
    void testListCoursesEndpoint() throws Exception {
        mockMvc.perform(get("/teacher/courses"))
                .andExpect(status().isOk())
                .andExpect(view().name("teacher/courses"));
    }

    @Test
    void testUnauthenticatedAccessRedirectsToLogin() throws Exception {
        mockMvc.perform(get("/teacher/students"))
                .andExpect(status().is3xxRedirection());
    }

    @Test
    @WithMockUser(username = "student1", roles = "STUDENT")
    void testStudentCannotAccessTeacherEndpoint() throws Exception {
        mockMvc.perform(get("/teacher/students"))
                .andExpect(status().isForbidden());
    }
}

