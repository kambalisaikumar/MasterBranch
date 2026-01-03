package stepDefinition;

import hooksStep.hooks;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pageObject.productDetailsPage;

public class productDetailsStepDef {

    private final productDetailsPage pdpPage;

    public productDetailsStepDef(productDetailsPage pdpPage) {
        this.pdpPage = pdpPage;
    }

    @And("^user click on (.*) on pdp$")
    public void userClickOnWouldYouLikeItBuilt(String fitting_position) throws InterruptedException {
        pdpPage.clickOnWouldYouLikeItBuilt(fitting_position);
        Thread.sleep(600);
    }

    @Then("^the user click on book selected appointment$")
    public void theUserClickOnBookSelectedAppointment() {
        pdpPage.bookSelectedAppointment();
    }

    @And("^the user selects a (.*) timeslot from the calender$")
    public void theUserSelectsATimeslotFromTheCalender(String slot) {
        pdpPage.selectTimeSlot(slot);
    }
}
