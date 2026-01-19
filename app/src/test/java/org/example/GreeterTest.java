package org.example;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

class HelloWorldTest {
 @Test
  void itHasAGreeting() {
    HelloWorld helloWorld = new HelloWorld();
    assertNotNull(helloWorld.getGreeting());
  }
}
