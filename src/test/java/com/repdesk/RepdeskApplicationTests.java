package com.repdesk;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "app.security.jwt-secret=test-secret-for-application-context-tests-32-bytes")
class RepdeskApplicationTests {

	@Test
	void contextLoads() {
	}

}
