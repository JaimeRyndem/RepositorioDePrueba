package myProject.StepsDefinitions;

import config.web.WebDriverHelper;
import config.web.WebDriverProperties;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.*;

import lombok.extern.java.Log;
import myProject.web.Pages.PagePq2;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.io.IOException;


@Log
public class StepDefinitions extends WebDriverHelper {

    WebDriver driver = null;
    Scenario scenario = null;
    public StepDefinitions() {
        driver = Hooks.driver;
        scenario = Hooks.scenario;
        windowsHandle.put("main", driver.getWindowHandle());
    }
    PagePq2 pagePq2 = new PagePq2();
    WebDriverProperties wdp = new WebDriverProperties();




    @Given("^The User fill username text box$")
    public void theUserFillUsernameTextBox() {
        pagePq2.fillUsername(driver, "gscruz");

    }

    @And("^The User fill password text box$")
    public void theUserFillPasswordTextBox() {
        pagePq2.fillPassword(driver, "tzwc2f.Pq02");
    }

    @When("^The User clicks Login button$")
    public void theUserClicksLoginButton() {
        pagePq2.clickLoginButton(driver);
    }

// para logearte con un usuario tomando las credenciales del archivo .properties
    @When("^the user is Logged in$")
    public void theUserIsLoggedIn() {
        pagePq2.login(driver, wdp.getMainUserName(), wdp.getMainPassword());
    }


    @When("^the EVI user is Logged in$")
    public void theEVIUserIsLoggedIn() {
        pagePq2.loginEVI(driver);
    }

    @And("^I saved a screenshot$")
    public void iSavedAScreenshot() throws IOException {
        takeScreenShot(driver, scenario);
    }
//--------------------------------------COTIZAR COTIZABLE--------------------------------------
    @And("the user go to the Cotizador and select client")
    public void theusergototheCotizadorandselectclient() throws InterruptedException {
        pagePq2.cotizador(driver);

    }
    @Then("the user send cotization")
    public void theUserSendCotization() throws InterruptedException {
        pagePq2.sendQuotation(driver);
        
    }

    @And("the user go to the AtenderCierre and select client")
    public void theUserGoToTheAtenderCierreAndSelectClient() throws InterruptedException {
        pagePq2.atenderCierre(driver);
    }

    @Then("the user establishes strategy and send")
    public void theUserEstablishesStrategyAndSend() {
        pagePq2.establishstrategy(driver);
    }

    @And("the user go to the module and select EVI and cot")
    public void theUserGoToTheModuleAndSelectEVIAndCot() throws InterruptedException {
        pagePq2.juntadiaria(driver);
    }

    @Then("the user confirm strategy and send")
    public void theUserConfirmStrategyAndSend() {
        pagePq2.publicar(driver);
    }

    @And("the user go to the moduleCF and continues process")
    public void theUserGoToTheModuleCFAndContinuesProcess() throws InterruptedException{
        pagePq2.cerraroferta(driver);
    }

    @Then("the user send close offer")
    public void theUserSendCloseOffer() throws InterruptedException {
        pagePq2.sendtoclose(driver);
    }

    @And("the user go to the moduleAPC and continues process")
    public void theUserGoToTheModuleAPCAndContinuesProcess() throws InterruptedException {
        pagePq2.promesadecompra(driver);
    }

    @Then("the user close sale whit OC")
    public void theUserCloseSaleWhitOC() {
        pagePq2.cerrarventaconOC(driver);
    }

    @Given("the ESAC user is Logged in")
    public void theESACUserIsLoggedIn() {
        pagePq2.loginESAC(driver);
    }

    @And("the user go to the module PP and continues process")
    public void theUserGoToTheModulePPAndContinuesProcess() throws InterruptedException {
        pagePq2.preptramitarP(driver);
    }

    @Then("the user send process order")
    public void theUserSendProcessOrder() {
        pagePq2.avanzaratramitar(driver);
    }

    @And("the user go to the module and select client and order")
    public void theUserGoToTheModuleAndSelectClientAndOrder() throws InterruptedException {
        pagePq2.Tramitar(driver);
    }

    @Then("the user process order")
    public void theUserProcessOrder() throws InterruptedException {
        pagePq2.sendOrder(driver);
    }

    @Given("the CordEVI user is Logged in")
    public void theCordEVIUserIsLoggedIn() {
        pagePq2.loginCordEVI(driver);
    }

    @And("the user send a requisicion")
    public void theUserSendARequisicion() throws InterruptedException {
        pagePq2.requisicion(driver);
    }

    @Then("the user send requisition")
    public void theUserSendRequisition() {
        pagePq2.sendRequisition(driver);
    }
}
