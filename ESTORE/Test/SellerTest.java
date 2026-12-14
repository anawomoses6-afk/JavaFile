package Estore;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SellerTest {

    @Test
    public void testCreateSeller() {
        Seller seller = new Seller();

        assertNotNull(seller);
    }

    @Test
    public void testSellerInheritsFromUser() {
        Seller seller = new Seller();

        assertTrue(seller instanceof User);
    }
}