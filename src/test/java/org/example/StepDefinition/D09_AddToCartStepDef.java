package org.example.StepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.Pages.P09_CartPage;
import org.openqa.selenium.By;
import org.testng.Assert;

import static org.example.StepDefinition.Hooks.waitFor;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class D09_AddToCartStepDef {
    P09_CartPage cart=new P09_CartPage();

    @Given("user go to home page")
    public void user_go_to_home_page() {
        waitFor(elementToBeClickable(By.cssSelector("a[href=\"/htc-one-m8-android-l-50-lollipop\"]")));
    }

    @When("user add HTC_M8Android to the cart")
    public void user_add_HTC_M8Android_to_the_cart() {
        cart.htc().click();
        waitFor(elementToBeClickable(By.id("add-to-cart-button-18")));
    }

    @And("user click add_to_cart button_1")
    public void user_click_add_to_cart_button_1() {
        cart.adtocharthtc().click();
        waitFor(visibilityOfElementLocated(By.cssSelector("div[class=\"bar-notification success\"]")));
    }

    @Then("success message appears_1")
    public void success_message_appears_1(){
        String expected="The product has been added to your shopping cart";
        String actual=cart.message1().getText();
        Assert.assertTrue(actual.contains(expected),"HTC One M8 Android L 5.0 Lollipop is added successfully!");
        System.out.println("HTC One M8 Android L 5.0 Lollipop is added successfully!");
    }

    @When("user add nokia_lumia_1020 to the cart")
    public void user_add_nokia_lumia_1020_to_the_cart() {
        cart.nokialumia().click();
        waitFor(elementToBeClickable(By.id("add-to-cart-button-20")));

    }

    @And("user click add_to_cart button_2")
    public void user_click_add_to_cart_button_2() {
        cart.addtochartnokia().click();
        waitFor(visibilityOfElementLocated(By.cssSelector("div[class=\"bar-notification success\"]")));
    }

    @Then("success message appears_2")
    public void success_message_appears_2(){
        String expected="The product has been added to your shopping cart";
        String actual=cart.message1().getText();
        Assert.assertTrue(actual.contains(expected),"Nokia Lumia 1020 is added successfully!");
        System.out.println("Nokia Lumia 1020 is added successfully!");
    }

    @When("user add gift card to the cart")
    public void user_add_gift_card_to_the_cart() {
        cart.giftcardbtn().click();
        waitFor(elementToBeClickable(By.cssSelector("a[href=\"/50-physical-gift-card\"]")));
        cart.physicalgiftcard().click();
        waitFor(visibilityOfElementLocated(By.id("giftcard_44_RecipientName")));
    }

    @And("user fills the mandatory fields")
    public void user_fills_the_mandatory_fields(){
        cart.recipentname().sendKeys("Mohamed");
        cart.sendername().sendKeys("Ahmed");
        cart.messagename().sendKeys("Thank you");
    }

    @And("user click add_to_cart button_3")
    public void user_click_add_to_cart_button_3() {
        cart.physicgiftbutn().click();
        waitFor(visibilityOfElementLocated(By.cssSelector("div[class=\"bar-notification success\"]")));
    }

    @Then("success message appears_3")
    public void success_message_appears_3(){
        String expected="The product has been added to your shopping cart";
        String actual=cart.message1().getText();
        Assert.assertTrue(actual.contains(expected),"$50 Physical Gift Card is added successfully!");
        System.out.println("$50 Physical Gift Card is added successfully!");
    }

}
