package com.shahporan.assignment.controller;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Unit Test: Tests AuthController methods directly (no Spring context)
class AuthControllerTest {

    @Test
    void testLoginReturnsLoginView() {
        AuthController controller = new AuthController();
        assertEquals("login", controller.login());
    }

    @Test
    void testDashboardReturnsDashboardView() {
        AuthController controller = new AuthController();
        assertEquals("dashboard", controller.dashboard());
    }

    @Test
    void testRootRedirectsToLogin() {
        AuthController controller = new AuthController();
        assertEquals("redirect:/login", controller.root());
    }
}

