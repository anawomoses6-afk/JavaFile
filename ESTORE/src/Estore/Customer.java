package Estore;

import java.util.ArrayList;
import java.util.List;

public class Customer extends User {

    private List<BillingInformation> billingInformation;
    private ShoppingCart shoppingCart;

    public Customer() {
        billingInformation = new ArrayList<>();
        shoppingCart = new ShoppingCart();
    }

    public List<BillingInformation> getBillingInformation() {
        return billingInformation;
    }

    public ShoppingCart getShoppingCart() {
        return shoppingCart;
    }
}