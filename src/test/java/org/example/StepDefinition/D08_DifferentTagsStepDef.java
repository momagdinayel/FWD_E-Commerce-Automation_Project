package org.example.StepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.example.Pages.P08_DifferentTagsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import static org.example.StepDefinition.Hooks.waitFor;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class D08_DifferentTagsStepDef {
    P08_DifferentTagsPage tagsPage=new P08_DifferentTagsPage();

    @Given("navigate to digital downloads")
    public void navigate_to_digital_download() {
        waitFor(visibilityOfElementLocated(By.className("ico-logout")));
        String url = "https://demo.nopcommerce.com/digital-downloads";
        Hooks.driver.navigate().to(url);
        waitFor(elementToBeClickable(By.cssSelector("a[href=\"/cool\"]")));
    }

    @When("select cool from popular tags")
    public void select_cool_from_popular_tags() {
        tagsPage.cool().click();
        By col=By.cssSelector("div[class=\"page-title\"] h1");
        waitFor(textToBePresentInElementLocated(col, "Products tagged with 'cool'"));
        WebElement cool=Hooks.driver.findElement(col);
        String actual=cool.getText();
        String expected="Products tagged with 'cool'";
        Assert.assertTrue(actual.contains(expected),"Cool tag is selected");
    }

    @And("select game from popular tags")
    public void select_game_from_popular_tags() {
        tagsPage.game().click();
        By col=By.cssSelector("div[class=\"page-title\"] h1");
        waitFor(textToBePresentInElementLocated(col, "Products tagged with 'game'"));
        WebElement cool=Hooks.driver.findElement(col);
        String actual=cool.getText();
        String expected="Products tagged with 'game'";
        Assert.assertTrue(actual.contains(expected),"game tag is selected");
    }

    @And("select computer from popular tags")
    public void select_computer_from_popular_tags() {
        tagsPage.computer().click();
        By col=By.cssSelector("div[class=\"page-title\"] h1");
        waitFor(textToBePresentInElementLocated(col, "Products tagged with 'computer'"));
        WebElement cool=Hooks.driver.findElement(col);
        String actual=cool.getText();
        String expected="Products tagged with 'computer'";
        Assert.assertTrue(actual.contains(expected),"computer tag is selected");
    }

}
