package com.shahporan.assignment.controller;

import com.shahporan.assignment.controller.AuthController;
import org.junit.jupiter.api.Test;
import org.springframework.ui.Model;

import static org.junit.jupiter.api.Assertions.*;

class AuthControllerTest {
    @Test
    void testLoginPage() {
        AuthController controller = new AuthController();
        String view = controller.loginPage();
        assertEquals("login", view);
    }
}

