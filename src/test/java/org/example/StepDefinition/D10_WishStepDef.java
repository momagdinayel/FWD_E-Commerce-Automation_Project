package org.example.StepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.Pages.P10_WishPage;
import org.openqa.selenium.By;
import org.testng.Assert;

import static org.example.StepDefinition.Hooks.waitFor;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class D10_WishStepDef {
    P10_WishPage wish=new P10_WishPage();

    @When("click on HTC_One_M8_Android")
    public void click_on_HTC_One_M8_Android() {
        waitFor(elementToBeClickable(By.cssSelector("a[href=\"/htc-one-m8-android-l-50-lollipop\"]")));
        wish.htc().click();
        waitFor(visibilityOfElementLocated(By.id("add-to-wishlist-button-18")));
    }
    @And("add HTC_One_M8_Android to wishlist")
    public void add_HTC_One_M8_Android_to_wishlist() {
        wish.addHTCtoWish().click();
        waitFor(visibilityOfElementLocated(By.cssSelector("div[class=\"bar-notification success\"]")));
    }

    @Then("success message appears__1")
    public void success_message_appears__1(){
        String actual=wish.notificationmessage().getText();
        String expected="The product has been added to your wishlist";
        Assert.assertTrue(actual.contains(expected),"HTC One M8 Android L 5.0 Lollipop is added to wishlist");
        System.out.println("HTC One M8 Android L 5.0 Lollipop is added to wishlist");
    }

    @When("click on Portable_Sound_Speakers")
    public void click_on_Portable_Sound_Speakers() {
        waitFor(elementToBeClickable(By.cssSelector("a[href=\"/portable-sound-speakers\"]")));
        wish.portableSpeakers().click();
        waitFor(visibilityOfElementLocated(By.id("add-to-wishlist-button-23")));
    }

    @And("add Portable_Sound_Speakers to wishlist")
    public void add_Portable_Sound_Speakers_to_wishlist() {
        wish.addPortableSpeakersbtn().click();
        waitFor(visibilityOfElementLocated(By.cssSelector("div[class=\"bar-notification success\"]")));
    }

    @Then("success message appears__2")
    public void success_message_appears__2() {
        String actual=wish.notificationmessage().getText();
        String expected="The product has been added to your wishlist";
        Assert.assertTrue(actual.contains(expected),"Portable Sound Speakers is added to wishlist");
        System.out.println("Portable Sound Speakers is added to wishlist");
    }

    @When("go to digital_downloads")
    public void go_to_digital_downloads() {
        wish.digitalDownloads().click();
        waitFor(elementToBeClickable(By.cssSelector("a[href=\"/science-faith\"]")));
    }

    @And("click on Science_and_Faith")
    public void click_on_Science_and_Faith() {
        wish.scienceandfaith().click();
        waitFor(visibilityOfElementLocated(By.id("add-to-wishlist-button-36")));
    }

    @And("fill mandatory field")
    public void fill_mandatory_field(){
        wish.priceField().sendKeys("50");
    }

    @And("click on add_to_wishlist")
    public void click_on_add_to_wishlist() {
        wish.addScienceFaithtoCart().click();
        waitFor(visibilityOfElementLocated(By.cssSelector("div[class=\"bar-notification success\"]")));
    }

    @Then("success message appears__3")
    public void success_message_appears__3(){
        String actual=wish.notificationmessage().getText();
        String expected="The product has been added to your wishlist";
        Assert.assertTrue(actual.contains(expected),"Science & Faith is added to wishlist");
        System.out.print("Science & Faith is added to wishlist");
    }



}
