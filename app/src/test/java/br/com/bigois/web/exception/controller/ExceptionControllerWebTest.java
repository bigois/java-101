package br.com.bigois.web.exception.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.blankOrNullString;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ExceptionController.class)
class ExceptionControllerWebTest {
	@Autowired
	private MockMvc mockMvc;

	@Test
	void shouldReturnBothFieldErrors() throws Exception {
		String request = """
				{
				  "product": "",
				  "quantity": 0
				}
				""";

		mockMvc.perform(post("/v1/exception/validate")
						.contentType(MediaType.APPLICATION_JSON)
						.content(request))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.message").value("Request validation failed"))
				.andExpect(jsonPath("$.details[*].field").value(containsInAnyOrder("product", "quantity")))
				.andExpect(jsonPath("$.details[*].message").value(everyItem(not(blankOrNullString()))));
	}

	@Test
	void shouldAcceptAValidRequest() throws Exception {
		mockMvc.perform(post("/v1/exception/validate")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "product": "Mouse",
								  "quantity": 2
								}
								"""))
				.andExpect(status().isNoContent());
	}
}
