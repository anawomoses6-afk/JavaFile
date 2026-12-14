package Estore;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {

    @Test
    public void testCreateProduct() {
        Product product = new Product(
                "P001",
                "Samsung Television",
                250000,
                "Smart television",
                ProductCategory.ELECTRONICS
        );

        assertNotNull(product);
    }

    @Test
    public void testProductId() {
        Product product = new Product(
                "P001", "Samsung Television", 250000,
                "Smart television", ProductCategory.ELECTRONICS
        );

        assertEquals("P001", product.getProductId());
    }

    @Test
    public void testProductName() {
        Product product = new Product(
                "P001", "Samsung Television", 250000,
                "Smart television", ProductCategory.ELECTRONICS
        );

        assertEquals("Samsung Television", product.getProductName());
    }

    @Test
    public void testProductPrice() {
        Product product = new Product(
                "P001", "Samsung Television", 250000,
                "Smart television", ProductCategory.ELECTRONICS
        );

        assertEquals(250000, product.getPrice());
    }

    @Test
    public void testProductDescription() {
        Product product = new Product(
                "P001", "Samsung Television", 250000,
                "Smart television", ProductCategory.ELECTRONICS
        );

        assertEquals("Smart television", product.getProductDescription());
    }

    @Test
    public void testProductCategory() {
        Product product = new Product(
                "P001", "Samsung Television", 250000,
                "Smart television", ProductCategory.ELECTRONICS
        );

        assertEquals(ProductCategory.ELECTRONICS,
                product.getProductCategory());
    }
}