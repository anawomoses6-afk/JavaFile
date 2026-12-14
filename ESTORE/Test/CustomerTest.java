package Estore;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {

    @Test
    public void testThatCustomerCanBeCreated() {
        Customer customer = new Customer();

        assertNotNull(customer);
    }

    @Test
    public void testThatCustomerInheritsFromUser() {
        Customer customer = new Customer();

        assertTrue(customer instanceof User);
    }

    @Test
    public void testThatCustomerHasBillingInformation() {
        Customer customer = new Customer();

        assertNotNull(customer.getBillingInformation());
    }

    @Test
    public void testThatBillingInformationIsInitiallyEmpty() {
        Customer customer = new Customer();

        assertTrue(customer.getBillingInformation().isEmpty());
    }

    @Test
    public void testThatCustomerHasShoppingCart() {
        Customer customer = new Customer();

        assertNotNull(customer.getShoppingCart());
    }
}