package checkout;

import base.BaseTest;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {
    @Test
    public void TestCheckout(){
        var store = homePage.clickShopNow();
        var cart = store.numberOfItemsToCart(1,2,4);
        var checkout = cart.goToCheckout();
        String fname = "Uwase";
        String lname = "Sophie";
        String company = "TheGym";
        String street = "KG123st";
        String country = "United States (US)";
        String address1 = "kigali";
        String address2 = "Gasabo";
        String city = "Kigali";
        String state ="Wyoming";
        String postcode ="0000";
        String phone ="(+250) 712-3456-78";
        String email ="uawse@mail.com";
        String comment="Your service is invaluable,\nWe thank you for your service though." +
                "\nAnd how you never stop to deliver good services.\n";
        String payment ="Cash on delivery";
        checkout.fillForm(
                fname, lname, company, street, country, address1,
                address2, city, state, postcode, phone, email,
                comment, payment
        );
    }
}
