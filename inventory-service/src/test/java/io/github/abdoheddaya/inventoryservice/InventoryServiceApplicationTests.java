package io.github.abdoheddaya.inventoryservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.beans.factory.annotation.Autowired;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.abdoheddaya.inventoryservice.query.entities.Category;
import io.github.abdoheddaya.inventoryservice.query.queries.CategoriesResponse;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class InventoryServiceApplicationTests {

	@Autowired
	ObjectMapper objectMapper;

	@Test
	void contextLoads() {
	}

	@Test
	void categoryResponseKeepsItsElementTypeAfterJsonSerialization() throws Exception {
		CategoriesResponse original = new CategoriesResponse(List.of(
				Category.builder().id("demo").name("Demo category").description("Test").build()));
		CategoriesResponse restored = objectMapper.readValue(
				objectMapper.writeValueAsBytes(original), CategoriesResponse.class);
		assertThat(restored.items()).hasSize(1);
		assertThat(restored.items().get(0).getId()).isEqualTo("demo");
	}
}
