package stepDefinition;

import hooksStep.hooks;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageObject.homePage;
import utilsFolder.getDataFromPropertyFile;
import utilsFolder.getUserDataFromJsonFile;

import java.io.IOException;
import java.util.Properties;

public class homePageStepDef {
    private Properties prop;
    private final homePage home;

    // PicoContainer will inject homePage automatically
    public homePageStepDef(homePage home) {
        this.home = home;
    }

    // Initialize home page for every scenario

    @Given("^the user lands on halfords homepage$")
    public void userLandsOnHomePage() {
        home.openingChromeDriver();
    }

    @And("^the user click on accept all cookie$")
    public void theUserClickOnAcceptAllCookie() {
        home.clickCookies();
    }

    @And("^user click on Account icon$")
    public void userClickOnAccountIcon() {
        home.clickOnAccountIcon();
    }

    @And("^user enter email and password in the log pop up$")
    public void userEnterEmailAndPasswordInTheLogPopUp() throws IOException {
        home.enterEmail(getUserDataFromJsonFile.getUserData().getUsername());
        home.enterPassword(getUserDataFromJsonFile.getUserData().getPassword());
    }

    @And("^user click on log in button$")
    public void userClickOnLogInButton() {
        home.clickOnLogin();
    }

    @And("^the user searches for the sku$")
    public void theUserSearchesForTheSku() throws IOException {
        prop = getDataFromPropertyFile.loadProperties();
        String sku = prop.getProperty("cnc");
        home.searchSku(sku);
    }

    @And("^the user waits for the page to load$")
    public void theUserWaitsForThePageToLoad() {
        home.waitForPageLoad(50);
    }

    @And("^user enter vrn postcode on motoring page$")
    public void enterVrnPostcode() {
        home.enterVrn();
        home.clickOnFindButton();
    }

    @And("^the user click on motoring on the global header menu$")
    public void theUserClickOnMotoringOnTheGlobalHeaderMenu() {
        home.clickOnMotoring();
    }

    @And("^the user enter postcode (.*) on pdp$")
    public void theUserEnterPostcodeOnPdp(String postcode) {
        home.enterPostCode(postcode);
    }

    @When("^the click on choose a collection day button$")
    public void theClickOnChooseACollectionDayButton() {
        home.clickOnChooseACollectionDayButton();
    }
}
