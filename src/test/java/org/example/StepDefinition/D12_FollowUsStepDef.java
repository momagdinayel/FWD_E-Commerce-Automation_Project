package org.example.StepDefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.Pages.P12_FollowUsPage;
import org.testng.Assert;
import java.util.ArrayList;

import static org.example.StepDefinition.Hooks.waitFor;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class D12_FollowUsStepDef {
    P12_FollowUsPage follow=new P12_FollowUsPage();
    @When("user click on facebook")
    public void click_facebook() {
        follow.facebook().click();
        waitFor(numberOfWindowsToBe(2));
        ArrayList<String> tabs=new ArrayList<>(Hooks.driver.getWindowHandles());
        Hooks.driver.switchTo().window(tabs.get(1));
        waitFor(not(urlToBe("about:blank")));
        System.out.println(Hooks.driver.getCurrentUrl());
        System.out.println(Hooks.driver.getTitle());
    }

    @Then("^navigated to facebook \"(.*)\"$")
    public void navigate_facebook(String url) {
        Assert.assertEquals(Hooks.driver.getCurrentUrl(),url);
        ArrayList<String> tabs=new ArrayList<>(Hooks.driver.getWindowHandles());
        Hooks.driver.close();
        Hooks.driver.switchTo().window(tabs.get(0));
    }

    @When("user click on twitter")
    public void click_twitter() {
        follow.twitter().click();
        waitFor(numberOfWindowsToBe(2));
        ArrayList<String> tabs=new ArrayList<>(Hooks.driver.getWindowHandles());
        Hooks.driver.switchTo().window(tabs.get(1));
        waitFor(not(urlToBe("about:blank")));
        System.out.println(Hooks.driver.getCurrentUrl());
        System.out.println(Hooks.driver.getTitle());
    }

    @Then("^navigated to twitter \"(.*)\"$")
    public void navigate_twitter(String url) {
        Assert.assertEquals(Hooks.driver.getCurrentUrl(),url);
        ArrayList<String> tabs=new ArrayList<>(Hooks.driver.getWindowHandles());
        Hooks.driver.close();
        Hooks.driver.switchTo().window(tabs.get(0));
    }

    @When("user click on rss")
    public void click_rss() {
        follow.rss().click();
        waitFor(numberOfWindowsToBe(2));
        ArrayList<String> tabs=new ArrayList<>(Hooks.driver.getWindowHandles());
        Hooks.driver.switchTo().window(tabs.get(1));
        waitFor(not(urlToBe("about:blank")));
        System.out.println(Hooks.driver.getCurrentUrl());
        System.out.println(Hooks.driver.getTitle());
    }

    @Then("^navigated to rss \"(.*)\"$")
    public void navigate_rss(String url) {
        Assert.assertEquals(Hooks.driver.getCurrentUrl(),url);
        ArrayList<String> tabs=new ArrayList<>(Hooks.driver.getWindowHandles());
        Hooks.driver.close();
        Hooks.driver.switchTo().window(tabs.get(0));
    }

    @When("user click on youtube")
    public void click_youtube() {
        follow.youtube().click();
        waitFor(numberOfWindowsToBe(2));
        ArrayList<String> tabs=new ArrayList<>(Hooks.driver.getWindowHandles());
        Hooks.driver.switchTo().window(tabs.get(1));
        waitFor(not(urlToBe("about:blank")));
        System.out.println(Hooks.driver.getCurrentUrl());
        System.out.println(Hooks.driver.getTitle());

    }

    @Then("^navigated to youtube \"(.*)\"$")
    public void navigate_youtube(String url) {
        Assert.assertEquals(Hooks.driver.getCurrentUrl(),url);
        ArrayList<String> tabs=new ArrayList<>(Hooks.driver.getWindowHandles());
        Hooks.driver.close();
        Hooks.driver.switchTo().window(tabs.get(0));

    }

}
