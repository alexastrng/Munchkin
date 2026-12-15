package it.unibo.munchkin;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

class AppTest {
    @Test
    void appHasAGreeting() {
        assertNotNull(App.getGreeting(), "app should have a greeting");
    }
}
