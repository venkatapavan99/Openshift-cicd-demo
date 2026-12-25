
package com.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DemoApplicationTest {

    @Test
    void testHome() {
        DemoApplication app = new DemoApplication();
        assertEquals("Welcome to OpenShift CI/CD", app.home());
    }

    @Test
    void testHealth() {
        DemoApplication app = new DemoApplication();
        assertEquals("Application is healthy", app.health());
    }

    @Test
    void testVersion() {
        DemoApplication app = new DemoApplication();
        assertEquals("Version 1.0.0", app.version());
    }
}
