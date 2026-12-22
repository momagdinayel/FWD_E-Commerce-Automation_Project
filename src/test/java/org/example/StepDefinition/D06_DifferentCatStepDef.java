package org.example.StepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import io.cucumber.messages.types.Hook;
import org.example.Pages.P06_DifferentCatPage;
import org.openqa.selenium.By;
import org.testng.Assert;

import static org.example.StepDefinition.Hooks.waitFor;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class D06_DifferentCatStepDef {
    P06_DifferentCatPage category=new P06_DifferentCatPage();

    @When("user select Computer categories then software subcategory")
    public void user_select_Computer_categories_then_software_subcategory() {
        waitFor(visibilityOfElementLocated(By.xpath("//ul[@class=\"top-menu notmobile\"]//li//a[@href=\"/computers\"]")));
        category.computersthensoftware();
        waitFor(urlContains("/software"));
        String expected="Software";
        String actual=Hooks.driver.findElement(By.xpath("//div[@class=\"page-title\"]//h1")).getText();
        Assert.assertTrue(actual.contains(expected));
        Assert.assertTrue(Hooks.driver.getCurrentUrl().contains("https://demo.nopcommerce.com/software"));
    }

    @And("user choose Books categories")
    public void user_choose_Books_categories() {
        waitFor(visibilityOfElementLocated(By.xpath("//ul[@class=\"top-menu notmobile\"]//li//a[@href=\"/books\"]")));
        category.books().click();
        waitFor(urlContains("/books"));
        String expected="Books";
        String actual=Hooks.driver.findElement(By.xpath("//div[@class=\"page-title\"]//h1")).getText();
        Assert.assertTrue(actual.contains(expected),"Actual result is same as expected");
        Assert.assertTrue(Hooks.driver.getCurrentUrl().contains("https://demo.nopcommerce.com/books"));
    }

    @And("user select Electronics categories then cell phones subcategory")
    public void user_select_Electronics_categories_then_cell_phones_subcategory() {
        waitFor(visibilityOfElementLocated(By.cssSelector("a[href=\"/electronics\"]")));
        category.electronicsthencellphones();
        waitFor(urlContains("/cell-phones"));
        String expected="Cell phones";
        String actual=Hooks.driver.findElement(By.xpath("//div[@class=\"page-title\"]//h1")).getText();
        Assert.assertTrue(actual.contains(expected),"Actual result is same as expected");
        Assert.assertTrue(Hooks.driver.getCurrentUrl().contains("https://demo.nopcommerce.com/cell-phones"));
    }

    @And("user choose Gift Cards categories")
    public void user_choose_Gift_Cards_categories() {
        waitFor(visibilityOfElementLocated(By.xpath("//ul[@class=\"top-menu notmobile\"]//li//a[@href=\"/gift-cards\"]")));
        category.giftcards().click();
        waitFor(urlContains("/gift-cards"));
        String expected="Gift Cards";
        String actual=Hooks.driver.findElement(By.xpath("//div[@class=\"page-title\"]//h1")).getText();
        Assert.assertTrue(actual.contains(expected),"Actual result is same as expected");
        Assert.assertTrue(Hooks.driver.getCurrentUrl().contains("https://demo.nopcommerce.com/gift-cards"));
    }

}
