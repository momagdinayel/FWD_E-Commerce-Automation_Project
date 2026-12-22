package org.example.StepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import org.example.Pages.P07_FilterWColorPage;
import org.openqa.selenium.By;

import static org.example.StepDefinition.Hooks.waitFor;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class D07_FilterWColorStepDef {
    P07_FilterWColorPage filter=new P07_FilterWColorPage();

    @And("user select shoes from apparel")
    public void user_select_Apparel_category_then_Shoes_subcategory() {
        waitFor(visibilityOfElementLocated(By.xpath("//ul[@class=\"top-menu notmobile\"]//li//a[@href=\"/apparel\"]")));
        filter.Apparelthenshoes().click();
        waitFor(urlContains("/shoes"));
    }

    @And("filter by Red color")
    public void filter_by_Red_color() {
        filter.filteredcolorbutn().click();
        waitFor(elementSelectionStateToBe(By.cssSelector("input[id=\"attribute-option-15\"]"), true));
    }
}
