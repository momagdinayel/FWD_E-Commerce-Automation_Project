package org.example.StepDefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.Pages.P05_SwitchCurrency;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import static org.example.StepDefinition.Hooks.waitFor;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class D05_SwitchCurrencyStepDef {
    P05_SwitchCurrency currency=new P05_SwitchCurrency();

    @When("user choose Euro from dropdown menu")
    public void user_choose_Euro_from_dropdown_menu() {
        WebElement select = currency.chooseEuro();
        // choosing a currency reloads the page: wait for the old dropdown to go stale and the new one to appear
        waitFor(stalenessOf(select));
        waitFor(visibilityOfElementLocated(By.id("customerCurrency")));
    }

    @Then("euro is selected successfully")
    public void euro_is_selected_successfully() {
        String selected=Hooks.driver.findElement(By.cssSelector("select[onchange=\"setLocation(this.value)\"]")).getText();
        Assert.assertTrue(selected.contains("Euro"),"Euro is selected Successfully");
        currency.currencyEuro();
    }

    @When("user choose USD from dropdown menu")
    public void user_choose_USD_from_dropdown_menu() {
        WebElement select = currency.chooseUSD();
        waitFor(stalenessOf(select));
        waitFor(visibilityOfElementLocated(By.id("customerCurrency")));
    }

    @Then("usd is selected successfully")
    public void usd_is_selected_successfully() {
        String selected=Hooks.driver.findElement(By.cssSelector("select[onchange=\"setLocation(this.value)\"]")).getText();
        Assert.assertTrue(selected.contains("US Dollar"),"US Dollar is selected Successfully");
        currency.currencyDollar();
    }

}
