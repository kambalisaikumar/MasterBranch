package stepDefinition;

import hooksStep.hooks;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import pageObject.categoryListingPage;
import utilsFolder.getDataFromPropertyFile;

import java.io.IOException;
import java.util.Properties;

public class categoryListingStepDef {
    private Properties prop;
    private final categoryListingPage clp;
    public categoryListingStepDef(categoryListingPage clp) {
        this.clp = clp;
    }
    @And("^user select the first product from clp page$")
    public void userSelectTheFirstProductFromClpPage() throws IOException {
        prop = getDataFromPropertyFile.loadProperties();
        String sku = prop.getProperty("cnc");
        clp.userSelectsFirstProduct(sku);
    }
}
