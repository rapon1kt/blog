package com.raponi.blog;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.when;

import java.util.Set;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;

import io.github.cdimascio.dotenv.Dotenv;
import io.github.cdimascio.dotenv.DotenvEntry;

@SpringBootTest
class BlogApplicationTests {

	private static final String KEY = "BLOG_TEST_KEY";

	@AfterEach
	void cleanUp() {
		System.clearProperty(KEY);
	}

	@Test
	void shouldLoadDotenvAndStartApplication() {
		var args = new String[0];
		var dotenv = mock(Dotenv.class);
		when(dotenv.entries()).thenReturn(Set.of(new DotenvEntry(KEY, "value")));

		try (MockedStatic<Dotenv> dotenvStatic = mockStatic(Dotenv.class);
				MockedStatic<SpringApplication> spring = mockStatic(SpringApplication.class)) {

			dotenvStatic.when(Dotenv::load).thenReturn(dotenv);

			BlogApplication.main(args);

			assertEquals("value", System.getProperty(KEY));
			spring.verify(() -> SpringApplication.run(BlogApplication.class, args));
		}
	}

	@BeforeAll
	public static void setupEnv() {
		Dotenv dotenv = Dotenv.load();
		dotenv.entries().forEach(entry -> {
			System.setProperty(entry.getKey(), entry.getValue());
		});
	}

	@Test
	void contextLoads() {
	}

}
