package crud.spring;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	public void testWelcomeEndpoint() throws Exception {
		mockMvc.perform(get("/api/")
				.contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk());
	}

	@Test
	public void testHealthEndpoint() throws Exception {
		mockMvc.perform(get("/api/health")
				.contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk());
	}

	@Test
	public void testDocsEndpoint() throws Exception {
		mockMvc.perform(get("/api/docs")
				.contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk());
	}

	@Test
	public void testGetAllProducts() throws Exception {
		mockMvc.perform(get("/api/products")
				.contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk());
	}

	@Test
	public void testCreateProductWithValidData() throws Exception {
		String productJson = "{"
				+ "\"productName\": \"Test Product\","
				+ "\"description\": \"A test product\","
				+ "\"price\": 99.99,"
				+ "\"quantity\": 10,"
				+ "\"category\": \"Test\","
				+ "\"isActive\": true"
				+ "}";

		mockMvc.perform(post("/api/products")
				.contentType(MediaType.APPLICATION_JSON)
				.content(productJson))
				.andExpect(status().isCreated());
	}

	@Test
	public void testGetProductByIdNotFound() throws Exception {
		mockMvc.perform(get("/api/products/999")
				.contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isNotFound());
	}

	@Test
	public void testTotalProductCount() throws Exception {
		mockMvc.perform(get("/api/products/count/total")
				.contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk());
	}
}

