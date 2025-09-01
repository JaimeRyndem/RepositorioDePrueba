package myProject.web.Pages;

import config.web.WebDriverDataManagementHelper;
import config.web.WebDriverHelper;
import config.web.WebDriverProperties;
import myProject.web.PageObjects.PageObjetsPq2;
import org.apache.commons.lang3.StringUtils;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.SkipException;
import org.testng.util.Strings;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.Normalizer;
import java.time.Duration;
import java.util.List;

public class PagePq2 extends WebDriverHelper {

    WebDriverDataManagementHelper WDDMHelper = new WebDriverDataManagementHelper();
    WebDriverHelper webDriverHelper = new WebDriverHelper();                                                                 // Instancia de WebDriverHelper
    PageObjetsPq2 pageObjetsPq2 = new PageObjetsPq2();
    WebDriverProperties wdp = new WebDriverProperties();
    final Duration EXPLICIT_TIMEOUT = Duration.ofSeconds(20);

    private Integer opcionR;


    public void login(WebDriver driver, String user, String pass) {
        fillUsername(driver, user);
        fillPassword(driver, pass);
        clickLoginButton(driver);
    }

    public void fillUsername(WebDriver driver, String user){
        WebElement userNameElm = webDriverHelper.getElement(driver, pageObjetsPq2.usernameLoc);

        if(StringUtils.isEmpty(user)){
            throw new SkipException("Variable user is empty");
        }

        if(userNameElm!=null){
            userNameElm.sendKeys(user);
        }else{
            throw new SkipException("Username text box is not present");
        }
    }

    public void fillPassword(WebDriver driver, String password){
        WebElement userPasswordElm = webDriverHelper.getElement(driver, pageObjetsPq2.passwordLoc);

        if(StringUtils.isEmpty(password)){
            throw new SkipException("Variable password is empty");
        }

        if(userPasswordElm!=null){
            userPasswordElm.sendKeys(password);
        }else{
            throw new SkipException("Password text box is not present");
        }
    }

    public void clickLoginButton(WebDriver driver){
        WebElement loginButtonElm = webDriverHelper.getElement(driver, pageObjetsPq2.loginBtnLoc);

        if(loginButtonElm!=null){
            loginButtonElm.click();
        }else{
            throw new SkipException("Login Button is not present");
        }
    }
    public void changeconditions(WebDriver driver) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, EXPLICIT_TIMEOUT);
        if (!webDriverHelper.isWebElementDisplayed(driver,pageObjetsPq2.catalogoLoc )){
            WebElement menuELm = webDriverHelper.getElement(driver,pageObjetsPq2.menuLoc);
            if(menuELm!= null){
                menuELm.click();
            }else {
                throw new SkipException("Menu element is not present");
            }
        }
        WebElement catalogoElm = webDriverHelper.getElement(driver, pageObjetsPq2.catalogoLoc);
        if (catalogoElm!=null) {
            catalogoElm.click();
        }else{
            throw new SkipException("Catalogo element is not present");
        }
        wait.until(ExpectedConditions.elementToBeClickable(pageObjetsPq2.catClientesLoc));
        if (!webDriverHelper.isWebElementDisplayed(driver,pageObjetsPq2.catClientesLoc )) {
            WebElement menuELm = webDriverHelper.getElement(driver, pageObjetsPq2.menuLoc);
            if (menuELm != null) {
                menuELm.click();
            } else {
                throw new SkipException("Menu element is not present");
            }
        }
        WebElement catClientesElm = webDriverHelper.getElement(driver, pageObjetsPq2.catClientesLoc);
        if (catalogoElm!=null){
            catClientesElm.click();
        }else{
            throw new SkipException("Cat Clientes element is not present");
        }

       Thread.sleep(6000);

        WebElement searchElm = webDriverHelper.getElement(driver, pageObjetsPq2.searchLoc);
        if (searchElm!=null) {
            searchElm.click();
            searchElm.sendKeys(clienteHappyPath(driver));
            searchElm.sendKeys(Keys.ENTER);
        }else{
            throw new SkipException("Search element is not present");
        }
        Thread.sleep(1500);
        WebElement clienteElm = webDriverHelper.getElement(driver, pageObjetsPq2.clientebusLoc);
        if (clienteElm!=null) {
            clienteElm.click();
        }else {
            throw new SkipException("Cliente element is not present");
        }
        Thread.sleep(6000);
        WebElement cobrosElm = webDriverHelper.getElement(driver, pageObjetsPq2.cobrosLoc);
        if (cobrosElm!=null){
            cobrosElm.click();
        }else{
            throw new SkipException("Cobros element is not present");
        }
        Thread.sleep(2000);
        WebElement btneditarElm = webDriverHelper.getElement(driver, pageObjetsPq2.btneditarLoc);
        if (btneditarElm!=null){
            btneditarElm.click();
        }else{
            throw new SkipException("Editar button is not present");
        }
        WebElement condicionesdropElm = webDriverHelper.getElement(driver, pageObjetsPq2.condicionesdropLoc);
        if (condicionesdropElm!=null){
            condicionesdropElm.click();
        }else {
            throw new SkipException("Condiciones dropdown is not present");
        }
        WebElement prepagoElm = webDriverHelper.getElement(driver, pageObjetsPq2.prepagoLoc);
        if (prepagoElm!=null){
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", prepagoElm);
            prepagoElm.click();
        }else{
            throw new SkipException("Prepago element is not present");
        }
        WebElement guardarElm = webDriverHelper.getElement(driver, pageObjetsPq2.guardarLoc);
        if (guardarElm!=null){
            guardarElm.click();
        }else{
            throw new SkipException("Guardar button is not present");
        }
        Thread.sleep(6000);
        if (!webDriverHelper.isWebElementDisplayed(driver, pageObjetsPq2.pendientesLoc)) {
            WebElement menuELm = webDriverHelper.getElement(driver, pageObjetsPq2.menuLoc);
            if (menuELm != null) {
                menuELm.click();
            } else {
                throw new SkipException("Menu element is not present");
            }
        }
        WebElement pendientesElm = webDriverHelper.getElement(driver, pageObjetsPq2.pendientesLoc);
        if (pendientesElm!=null){
            pendientesElm.click();
        }else {
            throw new SkipException("Pendientes element is not present");
        }
        Thread.sleep(2000);
        WebElement buzonesElm = webDriverHelper.getElement(driver, pageObjetsPq2.buzonesLoc);
        if (buzonesElm!=null){
            buzonesElm.click();
        }else{
            throw new SkipException("Buzones element is not present");
        }
        wait.until(ExpectedConditions.elementToBeClickable(pageObjetsPq2.buscadorLoc));
        WebElement buscadorElm = webDriverHelper.getElement(driver, pageObjetsPq2.buscadorLoc);
        if (buscadorElm!=null){
            buscadorElm.sendKeys(clienteHappyPath(driver));
            buscadorElm.sendKeys(Keys.ENTER);
        }else{
            throw new SkipException("Buscador element is not present");
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageObjetsPq2.correoLoc));
        List<WebElement> correos = webDriverHelper.getElements(driver, pageObjetsPq2.correoLoc);
        WebElement correoElm = correos.get(0);
        if (correoElm!=null){
            correoElm.click();
        }else{
            throw new SkipException("Correo element is not present");
        }
    }
    private void changelocation(WebDriver driver) throws InterruptedException{
        List<WebElement> Datacliente = webDriverHelper.getElements(driver, pageObjetsPq2.dataclienteLoc);
        WebElement first = Datacliente.get(0);
        WebElement ruta = Datacliente.get(2);
        Integer op=0;
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom='90%'");
        while (!(first.getText().equalsIgnoreCase(WDDMHelper.aceptaparciales()) && ruta.getText().equalsIgnoreCase(WDDMHelper.ruta()))) {
            List<WebElement> dropdowns = driver.findElements(pageObjetsPq2.locationLoc);
            WebElement direccionElm = dropdowns.get(1);
            if (direccionElm!=null) {
                direccionElm.click();
            }else {
                throw new SkipException("Location dropdown is not present");
            }
            List<WebElement> direcciones = driver.findElements(pageObjetsPq2.direccionLoc);
            WebElement direccion = direcciones.get(op);
            if (direccion!=null) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", direccion);
                direccion.click();
            }else {
                throw new SkipException("Direccion element is not present");
            }
            op++;
            if (op== dropdowns.size()-1) {
                throw new SkipException("No se encontró la dirección deseada");
            }
        }
    }

    private void envioCotizacion(WebDriver driver)throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, EXPLICIT_TIMEOUT);
        Thread.sleep(2000);
        if (webDriverHelper.isWebElementDisplayed(driver,pageObjetsPq2.btnsendCotLoc)){
            webDriverHelper.getElement(driver, pageObjetsPq2.btnsendCotLoc).click();
        }else{
            throw new SkipException("Send Cotizacion button is not present");
        }
        wait.until(ExpectedConditions.elementToBeClickable(pageObjetsPq2.btnprevPdfLoc));
        if (webDriverHelper.isWebElementDisplayed(driver,pageObjetsPq2.btnprevPdfLoc)){
            webDriverHelper.getElement(driver, pageObjetsPq2.btnprevPdfLoc).click();
        }else{
            throw new SkipException("Preview PDF button is not present");
        }
        wait.until(ExpectedConditions.elementToBeClickable(pageObjetsPq2.btnsendmailCotLoc));
        if (webDriverHelper.isWebElementDisplayed(driver,pageObjetsPq2.btnsendmailCotLoc)){
            webDriverHelper.getElement(driver, pageObjetsPq2.btnsendmailCotLoc).click();
        }else{
            throw new SkipException("Send Mail Cotizacion button is not present");
        }
    }

    public void cotizador(WebDriver driver) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, EXPLICIT_TIMEOUT);
        if (!webDriverHelper.isWebElementDisplayed(driver, pageObjetsPq2.cotizarLoc)){
            WebElement menuELm = webDriverHelper.getElement(driver,pageObjetsPq2.menuLoc);
            if(menuELm!= null){
                menuELm.click();
            }
        }
        WebElement cotizarElm = webDriverHelper.getElement(driver, pageObjetsPq2.cotizarLoc);
        if(cotizarElm!= null){
            cotizarElm.click();
        }else{
            throw new SkipException("Cotizar lo cotizable element is not present");
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageObjetsPq2.buscadorLoc));
        WebElement buscadorElm = webDriverHelper.getElement(driver,pageObjetsPq2.buscadorLoc);
        if(buscadorElm != null){
            buscadorElm.sendKeys(clienteHappyPath(driver)); // Aquí debes poner el nombre del cliente que deseas buscar
        }else{
            throw new SkipException("Buscador element is not present");
        }
        wait.until(ExpectedConditions.elementToBeClickable(pageObjetsPq2.clienteLoc));
        List<WebElement> clientes = webDriverHelper.getElements(driver, pageObjetsPq2.clienteLoc);
        if(clientes!= null){
            WebElement clienteElm = clientes.get(0);
            clienteElm.click();
        }else{
            throw new SkipException("Cliente element is not present");
        }
        List<WebElement> Nuevas = webDriverHelper.getElements(driver, pageObjetsPq2.nuevacotLoc);
        WebElement primeraCotNew = Nuevas.get(0);
        if(primeraCotNew!= null) {
            primeraCotNew.click();
        }else{
            System.out.println("No hay cotizaciones nuevas disponibles");
        }
        Thread.sleep(2000);
        changelocation(driver);
        List<String> folioDePartidas = WDDMHelper.obtenerListaFolios();
        for (int n=0;n<folioDePartidas.size(); n++) {
            WebElement searchElm = webDriverHelper.getElement(driver, pageObjetsPq2.searchLoc);
            if (searchElm != null) {
                searchElm.click();
                searchElm.clear();
                searchElm.sendKeys(folioDePartidas.get(n));
                Thread.sleep(1500);
                searchElm.sendKeys(Keys.ENTER);
            } else {
                throw new SkipException("Search element is not present");
            }
            Thread.sleep(1500);
            WebElement firstsearchElm = webDriverHelper.getElement(driver, pageObjetsPq2.firstsearchLoc);
            if (firstsearchElm != null) {
                firstsearchElm.click();
            } else {
                throw new SkipException("First search element is not present");
            }
            wait.until(ExpectedConditions.elementToBeClickable(pageObjetsPq2.agregaLoc));
            WebElement agregaElm = webDriverHelper.getElement(driver, pageObjetsPq2.agregaLoc);
            if (agregaElm != null) {
                agregaElm.click();
            } else {
                throw new SkipException("Agrega element is not present");
            }
        }
        String stock = "sí";
        if (stock.equals("sí")) {
            WebElement searchElm = webDriverHelper.getElement(driver, pageObjetsPq2.searchLoc);
            if (searchElm != null) {
                searchElm.click();
                searchElm.clear();
                searchElm.sendKeys(WDDMHelper.stock());
                Thread.sleep(1500);
                searchElm.sendKeys(Keys.ENTER);
            } else {
                throw new SkipException("Search element is not present");
            }
            Thread.sleep(1500);
            WebElement firstsearchElm = webDriverHelper.getElement(driver, pageObjetsPq2.firstsearchLoc);
            if (firstsearchElm != null) {
                firstsearchElm.click();
            } else {
                throw new SkipException("First search element is not present");
            }
            wait.until(ExpectedConditions.elementToBeClickable(pageObjetsPq2.agregaLoc));
            WebElement agregaElm = webDriverHelper.getElement(driver, pageObjetsPq2.agregaLoc);
            if (agregaElm != null) {
                agregaElm.click();
            } else {
                throw new SkipException("Agrega element is not present");
            }
        }
        Thread.sleep(2000);
        WebElement carritoElm = webDriverHelper.getElement(driver, pageObjetsPq2.carritoLoc);
        if (carritoElm != null) {
            carritoElm.click();
        }else{
            throw new SkipException("Carrito element is not present");
        }
        //Obtención del folio de la cotización
        By folioCotloc = By.xpath("//label[@class='folio']");
        WebElement folio = webDriverHelper.getElement(driver, folioCotloc);
        String texto = folio.getText();
        System.out.println(texto);
        String[] todoseparado = texto.split("5-");
        String separadouno = todoseparado[0];
        String Folio = todoseparado[1];
        System.out.println("Folio: " + Folio);
        guardarFolioEnJson(Folio); // Guarda en el JSON
        //Envío de cotización Local
        if (webDriverHelper.isWebElementDisplayed(driver, pageObjetsPq2.rutaforaneaLoc)) {
                wait.until(ExpectedConditions.elementToBeClickable(pageObjetsPq2.btnconfigfleteLoc));
                if (webDriverHelper.isWebElementDisplayed(driver,pageObjetsPq2.btnconfigfleteLoc)){
                    webDriverHelper.getElement(driver, pageObjetsPq2.btnconfigfleteLoc).click();
                }else{
                    throw new SkipException("Configurar flete button is not present");
                }
                wait.until(ExpectedConditions.elementToBeClickable(pageObjetsPq2.fleteultimamillaLoc));
                if (webDriverHelper.isWebElementDisplayed(driver,pageObjetsPq2.fleteultimamillaLoc)){
                    webDriverHelper.getElement(driver, pageObjetsPq2.fleteultimamillaLoc).click();
                }else{
                    throw new SkipException("Flete ultima milla button is not present");
                }
                Thread.sleep(3000);
                if (webDriverHelper.isWebElementDisplayed(driver,pageObjetsPq2.DHLfleteLoc)){
                    webDriverHelper.getElement(driver, pageObjetsPq2.DHLfleteLoc).click();
                }else{
                    throw new SkipException("DHL flete button is not present");
                }
                if (webDriverHelper.isWebElementDisplayed(driver,pageObjetsPq2.btnaceptar)){
                    webDriverHelper.getElement(driver, pageObjetsPq2.btnaceptar).click();
                }else{
                    throw new SkipException("Aceptar button is not present");
                }
        }
    }
//-----------------Para guardar el folio de la cotización enviada en el .json----------------
    public void guardarFolioEnJson(String folio) {
        String path = "src/test/resources/data/externalData.json";
        try {
            JSONParser parser = new JSONParser();
            JSONObject data = (JSONObject) parser.parse(new FileReader(path));
            JSONObject users = (JSONObject) data.get("HappyPath");
            JSONObject flujoUser = (JSONObject) users.get("datos");

            flujoUser.put("Folio", folio); // Actualiza el folio

            // Guarda los cambios
            FileWriter writer = new FileWriter(path);
            writer.write(data.toJSONString());
            writer.flush();
            writer.close();
        } catch (IOException | org.json.simple.parser.ParseException e) {
            e.printStackTrace();
        }
    }

    public void sendQuotation(WebDriver driver)throws InterruptedException {
            envioCotizacion(driver);
    }

    public By folio(WebDriver driver){
        String FolioCotizacion = "//label[contains(@class, 'pqf-card-title') and contains(text(), '')]";
        String folio2 = WDDMHelper.obtenerFolioDeFlujo(); // Aquí debes poner el folio que deseas buscar
        FolioCotizacion = FolioCotizacion.replace("''", "'" + folio2 + "'");
        By folioLoc = By.xpath(FolioCotizacion);
        System.out.println(folioLoc);
        return folioLoc;
    }

    public By ordendecompra(WebDriver driver) {
        String OrdenDeCompra = "//label[contains(@class, 'pqf-card-title') and contains(text(), '')]";
        String OC = OCHappyPath(driver); // Aquí debes poner el folio que deseas buscar
        OrdenDeCompra = OrdenDeCompra.replace("''", "'" + OC + "'");
        By OrdenDeCompraLoc = By.xpath(OrdenDeCompra);
        return OrdenDeCompraLoc;
    }

    public void atenderCierre(WebDriver driver) throws InterruptedException{
        WebDriverWait wait = new WebDriverWait(driver, EXPLICIT_TIMEOUT);
        if (!webDriverHelper.isWebElementDisplayed(driver, pageObjetsPq2.acierreLoc)){
            WebElement menuELm = webDriverHelper.getElement(driver,pageObjetsPq2.menuLoc);
            if(menuELm!= null){
                menuELm.click();
            }
        }
        WebElement acierreElm = webDriverHelper.getElement(driver, pageObjetsPq2.acierreLoc);
        if (acierreElm!= null){
            acierreElm.click();
        }else{
            throw new SkipException("Atender Cierre element is not present");
        }
        Thread.sleep(3000);
        WebElement buscadorElm = webDriverHelper.getElement(driver, pageObjetsPq2.buscadorLoc);
        if (buscadorElm!= null){
            buscadorElm.sendKeys(clienteHappyPath(driver));
        }else{
            throw new SkipException("Buscador element is not present");
        }
        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageObjetsPq2.clienteLoc));
        List<WebElement> clientes = webDriverHelper.getElements(driver, pageObjetsPq2.clienteLoc);
        if(clientes!= null){
            WebElement clienteElm = clientes.get(0);
            clienteElm.click();
        }else{
            throw new SkipException("Cliente element is not present");
        }
        Thread.sleep(5000);
        WebElement folioElm = webDriverHelper.getElement(driver, folio(driver));
        if (folioElm!= null){
            folioElm.click();
        }else{
            throw new SkipException("Folio element is not present");
        }
        WebElement opcstrategyElm = webDriverHelper.getElement(driver, pageObjetsPq2.opcstrategyLoc);
        if (opcstrategyElm!= null){
            opcstrategyElm.click();
        }else{
            throw new SkipException("Opc Strategy element is not present");
        }
        WebElement strategyElm = webDriverHelper.getElement(driver, pageObjetsPq2.strategyLoc);
        if (strategyElm!= null){
            strategyElm.click();
        }else{
            throw new SkipException("Strategy element is not present");
        }
        WebElement tacticElm = webDriverHelper.getElement(driver, pageObjetsPq2.tacticLoc);
        if (tacticElm!= null){
            tacticElm.click();
        }else{
            throw new SkipException("Tactic element is not present");
        }
        WebElement commentElm = webDriverHelper.getElement(driver, pageObjetsPq2.commentLoc);
        if (commentElm!= null){
            commentElm.sendKeys("Prueba rápida de cierre de cotización");
        }else{
            throw new SkipException("Comment element is not present");
        }
        WebElement acceptElm = webDriverHelper.getElement(driver, pageObjetsPq2.btnacceptLoc);
        if (acceptElm!= null){
            acceptElm.click();
        }else{
            throw new SkipException("Accept button is not present");
        }
    }

    public void establishstrategy(WebDriver driver) {
        WebElement establishElm = webDriverHelper.getElement(driver, pageObjetsPq2.establishLoc);
        if (establishElm!= null){
            establishElm.click();
        }else{
            throw new SkipException("Establish button is not present");
        }
    }

    public void juntadiaria(WebDriver driver) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, EXPLICIT_TIMEOUT);
        if (!webDriverHelper.isWebElementDisplayed(driver, pageObjetsPq2.juntaLoc)){
            WebElement menuELm = webDriverHelper.getElement(driver,pageObjetsPq2.menuLoc);
            if(menuELm!= null){
                menuELm.click();
            }
        }
        wait.until(ExpectedConditions.elementToBeClickable(pageObjetsPq2.juntaLoc));
        WebElement juntaElm = webDriverHelper.getElement(driver, pageObjetsPq2.juntaLoc);
        if (juntaElm!=null) {
            juntaElm.click();
        }else {
            throw new SkipException("Junta diaria element is not present");
        }
        Thread.sleep(3000);
        WebElement opclienteElm = webDriverHelper.getElement(driver, pageObjetsPq2.opclienteLoc);
        if (opclienteElm!=null){
            opclienteElm.click();
        }else{
            throw new SkipException("Op cliente element is not present");
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[normalize-space(text())='EVI']")));
        List<WebElement> dropdown = driver.findElements(By.xpath("//label[normalize-space(text())='EVI']"));
        if (dropdown!=null) {
            WebElement clienteElm = dropdown.get(1);
            clienteElm.click();
        }else {
            throw new SkipException("Dropdown for cliente is not present");
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageObjetsPq2.buscadorLoc));
        WebElement buscadorElm = webDriverHelper.getElement(driver, pageObjetsPq2.buscadorLoc);
        if (buscadorElm!=null) {
            buscadorElm.sendKeys("Gloria");
        }else {
            throw new SkipException("Buscador element is not present");
        }
        Thread.sleep(5000);
        List<WebElement> clientes = webDriverHelper.getElements(driver, pageObjetsPq2.clienteLoc);
        if(clientes!= null){
            WebElement clienteElm = clientes.get(0);
            clienteElm.click();
        }else{
            throw new SkipException("Cliente element is not present");
        }
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom='60%'"); // Cambia 80% por el nivel que desees



        if (webDriverHelper.isWebElementDisplayed(driver, folio(driver))){
            WebElement folioElm2 = webDriverHelper.getElement(driver, folio(driver));
            if (folioElm2!=null) {
                folioElm2.click();
            }else{
                throw new SkipException("Folio element is not present");
            }
        }else {
            List<WebElement> elementos = driver.findElements(By.xpath("//div[@class='info']"));
            for (int m = elementos.size() - 2; m >= 0; m--) {
                elementos = driver.findElements(By.xpath("//div[@class='info']"));
                wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='info']")));
                WebElement pestana = elementos.get(m);
                pestana.click();
                if (webDriverHelper.isWebElementDisplayed(driver, folio(driver))) {
                    break;
                }
            }
        }
        Thread.sleep(3000);
        WebElement folioElm2 = webDriverHelper.getElement(driver, folio(driver));
        if (folioElm2!=null) {
            folioElm2.click();
        }else{
            throw new SkipException("Folio element is not present");
        }
    }

    public  void publicar(WebDriver driver){
        WebElement btnpublicarElm = webDriverHelper.getElement(driver, pageObjetsPq2.btnpublicarLoc);
        if (btnpublicarElm!=null) {
            btnpublicarElm.click();
        }else {
            throw new SkipException("Publicar button is not present");
        }
    }

    public void cerraroferta(WebDriver driver) throws InterruptedException {
        if (!webDriverHelper.isWebElementDisplayed(driver, pageObjetsPq2.cOfertaLoc)){
            WebElement menuELm = webDriverHelper.getElement(driver,pageObjetsPq2.menuLoc);
            if(menuELm!= null){
                menuELm.click();
            }
        }
        WebElement cOfertaElm = webDriverHelper.getElement(driver, pageObjetsPq2.cOfertaLoc);
        if (cOfertaElm!= null){
            cOfertaElm.click();
        } else {
            throw new SkipException("Cerrar oferta element is not present");
        }
        WebElement buscadorElm = webDriverHelper.getElement(driver, pageObjetsPq2.buscadorLoc);
        if (buscadorElm!= null){
            buscadorElm.sendKeys(clienteHappyPath(driver));
        } else {
            throw new SkipException("Cliente is not present");
        }
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom='30%'");
        folio(driver);
        List<WebElement> opcionesde = driver.findElements(pageObjetsPq2.opcionesdeLoc);
        if (opcionesde.size()>1) {
            if (opcionesde != null) {
                for (int i = opcionesde.size() - 1; i >= 0; i--) {
                    opcionesde = driver.findElements(pageObjetsPq2.opcionesdeLoc);
                    WebElement opcion = opcionesde.get(i);
                    opcion.click();
                    if (webDriverHelper.isWebElementDisplayed(driver, folio(driver))) {
                        Thread.sleep(7000);
                        WebElement folioElm = webDriverHelper.getElement(driver, folio(driver));
                        folioElm.click();
                        break;
                    }
                    Thread.sleep(7000);
                    WebElement atrasElm = webDriverHelper.getElement(driver, pageObjetsPq2.atrasLoc);
                    atrasElm.click();
                }
            } else {
                throw new SkipException("No hay opciones de cliente disponibles");
            }
        }else {
            Thread.sleep(1500);
            opcionesde.get(0).click();
        }
        List<WebElement> validar = driver.findElements(By.xpath("//img[@class='default ng-star-inserted' and @src='assets/img/check-empty-green.svg']"));
        if (validar!= null) {
            WebElement todos = validar.get(0);
            todos.click();
        }else{
            throw new SkipException("No hay partidas disponibles para validar");
        }
        Thread.sleep(2000);
        WebElement btnresumirElm = webDriverHelper.getElement(driver, pageObjetsPq2.btnresumirLoc);
        if(btnresumirElm!= null) {
            btnresumirElm.click();
        }else{
            throw new SkipException("Resumir button is not present");
        }
        Thread.sleep(3000);
        WebElement pestanapromesaElm = webDriverHelper.getElement(driver, pageObjetsPq2.pestanapromesaLoc);
        if(pestanapromesaElm!= null) {
            pestanapromesaElm.click();
        }else {
            throw new SkipException("Pestaña promesa element is not present");
        }
        List<WebElement> partidas = driver.findElements(pageObjetsPq2.partidasLoc);
        if (partidas!= null) {
            WebElement marcartodas = partidas.get(0);
            marcartodas.click();
        }else {
            throw new SkipException("No hay partidas disponibles para marcar");
        }
        WebElement fechaElm = webDriverHelper.getElement(driver, pageObjetsPq2.fechaLoc);
        if(fechaElm != null) {
            fechaElm.click();
        }else {
            throw new SkipException("Fecha element is not present");
        }
        while(!webDriverHelper.isWebElementDisplayed(driver, pageObjetsPq2.diaLoc)){
            WebElement siguienteElm = webDriverHelper.getElement(driver, pageObjetsPq2.siguienteLoc);
            siguienteElm.click();
        }
        WebElement diaElm = webDriverHelper.getElement(driver, pageObjetsPq2.diaLoc);
        if (diaElm!= null) {
            diaElm.click();
        } else {
            throw new SkipException("Día element is not present");
        }
        WebElement comentElm = webDriverHelper.getElement(driver, pageObjetsPq2.comentLoc);
        if (comentElm!= null) {
            comentElm.sendKeys("Comentario de prueba");
        }else {
            throw new SkipException("Comment element is not present");
        }
        WebElement BpromesaElm = webDriverHelper.getElement(driver, pageObjetsPq2.BpromesaLoc);
        if (BpromesaElm!= null) {
            BpromesaElm.click();
        }else{
            throw new SkipException("Promesa de compra button is not present");
        }
        Thread.sleep(1000);
        WebElement regresarElm = webDriverHelper.getElement(driver, pageObjetsPq2.regresarLoc);
        if (regresarElm!= null) {
            regresarElm.click();
        }else {
            throw new SkipException("Regresar button is not present");
        }
        WebElement verresumenElm = webDriverHelper.getElement(driver, pageObjetsPq2.verresumenCOLoc);
        if (verresumenElm!= null) {
            verresumenElm.click();
        }else {
            throw new SkipException("Ver resumen button is not present");
        }
    }

    public void sendtoclose(WebDriver driver) throws InterruptedException {
        Thread.sleep(3000);
        WebElement aceptarElm = webDriverHelper.getElement(driver, pageObjetsPq2.aceptarLoc);
        aceptarElm.click();
    }

    public void promesadecompra(WebDriver driver) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, EXPLICIT_TIMEOUT);
        if (!webDriverHelper.isWebElementDisplayed(driver, pageObjetsPq2.promesaLoc)){
            WebElement menuELm = webDriverHelper.getElement(driver,pageObjetsPq2.menuLoc);
            if(menuELm!= null){
                menuELm.click();
            }
        }
        wait.until(ExpectedConditions.elementToBeClickable(pageObjetsPq2.promesaLoc));
        WebElement promesaElm = webDriverHelper.getElement(driver, pageObjetsPq2.promesaLoc);
        if (promesaElm!=null) {
            promesaElm.click();
        }else {
            throw new SkipException("Atender promesa de compra element is not present");
        }
        //Thread.sleep(3000);
        WebElement buscadorElm = webDriverHelper.getElement(driver, pageObjetsPq2.buscadorLoc);
        if (buscadorElm!=null) {
            buscadorElm.sendKeys(clienteHappyPath(driver));
        }else {
            throw new SkipException("Buscador element is not present");
        }
        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageObjetsPq2.clienteLoc));
        List<WebElement> clientes = webDriverHelper.getElements(driver, pageObjetsPq2.clienteLoc);
        if(clientes!= null){
            WebElement clienteElm = clientes.get(0);
            clienteElm.click();
        }else{
            throw new SkipException("Cliente element is not present");
        }
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom='30%'");
        WebElement buscarOCElm = webDriverHelper.getElement(driver, pageObjetsPq2.buscarOC);
        if (buscarOCElm!=null) {
            buscarOCElm.sendKeys(OCHappyPath(driver));
        }else {
            throw new SkipException("Buscar OC element is not present");
        }
        Thread.sleep(2000);
        WebElement folioElm2 = webDriverHelper.getElement(driver, folio(driver) );
        if (folioElm2!=null) {
            folioElm2.click();
        }else {
            throw new SkipException("Folio element is not present");
        }
        Thread.sleep(4000);
        List<WebElement> opciones = driver.findElements(pageObjetsPq2.chkpartidas);
        if (opciones!=null) {
            WebElement todas = opciones.get(0);
            todas.click();
        }else {
            throw new SkipException("No hay partidas disponibles para seleccionar");
        }
        WebElement agregarresumen = webDriverHelper.getElement(driver, pageObjetsPq2.btnagregarresumenLoc);
        if (agregarresumen!=null) {
            agregarresumen.click();
        }else {
            throw new SkipException("Agregar a resumen button is not present");
        }
        Thread.sleep(2000); // Espera 3 segundos
        WebElement verresumen = webDriverHelper.getElement(driver, pageObjetsPq2.verresumenAPCLoc);
        if (verresumen!=null) {
            verresumen.click();
        }else  {
            throw new SkipException("Ver resumen button is not present");
        }
        List<WebElement> confirmar = driver.findElements(By.xpath("//img[@src=\"assets/Images/pre-processing/active.svg\"]"));
        if (confirmar!=null) {
            for (int i = 0; i < confirmar.size(); i++) {
                WebElement confirmarElm = confirmar.get(i);
                confirmarElm.click();
            }
        }else {
            throw new SkipException("No se pueden seleccionar las partidas para confirmar");
        }
    }

    public void cerrarventaconOC(WebDriver driver) {
        WebElement cerrarOfertaElm = webDriverHelper.getElement(driver, pageObjetsPq2.cerrarOfertaLoc);
        cerrarOfertaElm.click();
    }

    public void preptramitarP(WebDriver driver) throws InterruptedException {
        if (!webDriverHelper.isWebElementDisplayed(driver, pageObjetsPq2.pretramitarLoc)){
            WebElement menuELm = webDriverHelper.getElement(driver,pageObjetsPq2.menuLoc);
            if(menuELm!= null){
                menuELm.click();
            }
        }
        WebElement promesaElm = webDriverHelper.getElement(driver, pageObjetsPq2.pretramitarLoc);
        if (promesaElm!=null) {
            promesaElm.click();
        }else {
            throw new SkipException("Pre tramitar element is not present");
        }
        Thread.sleep(3000);
        WebElement buscadorElm = webDriverHelper.getElement(driver, pageObjetsPq2.buscadorLoc);
        if (buscadorElm!=null) {
            buscadorElm.sendKeys(clienteHappyPath(driver));
        }else {
            throw new SkipException("Buscador element is not present");
        }
        Thread.sleep(4000);
        List<WebElement> clientes = webDriverHelper.getElements(driver, pageObjetsPq2.clienteLoc);
        if(clientes!= null){
            WebElement clienteElm = clientes.get(0);
            clienteElm.click();
        }else{
            throw new SkipException("Cliente element is not present");
        }
        Thread.sleep(5000);
        String NombreOC = "//span[contains(text(), '')]";
        String nombre = OCHappyPath(driver); // Aquí debes poner el nombre de la OC que deseas buscar
        NombreOC = NombreOC.replace("''", "'" + nombre + "'");
        List<WebElement> OC = driver.findElements(By.xpath(NombreOC));
        Thread.sleep(3000);
        if (OC!=null) {
            if (OC.size() > 1) {
                WebElement seleccionOC = OC.get(1);
                seleccionOC.click();
            } else {
                WebElement seleccionOC = OC.get(0);
                seleccionOC.click();
            }
        }else {
            throw new SkipException("No hay OCs disponibles para seleccionar");
        }
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom='50%'");
        List<WebElement> checkboxes = driver.findElements(By.xpath("//img[@src=\"assets/Images/pre-processing/active_gray.svg\"]"));
        if (checkboxes!=null) {
            for (int i = 0; i < checkboxes.size(); i++) {
                WebElement checkbox = checkboxes.get(i);
                checkbox.click();
            }
        }else {
            throw new SkipException("No hay checkboxes disponibles para seleccionar");
        }

         // Aquí puedes cambiar la opción según lo que necesites
        opcionR = 1;
        int tramitar = opcionR;
        switch (tramitar) {
            //-------Se pasa directo a tramitar sin ajustes-------
            case 1:
                break;
            //-------Se manda a gestionar intramitable con la primer partida con inconsistencias (cliente no acepta parciales)-------
            case 2:
                List<WebElement> partidas = driver.findElements(By.xpath("//img[@src=\"assets/Images/pre-processing/disable.svg\"]"));
                WebElement primeraPartida = partidas.get(0);
                primeraPartida.click();
                By presentacionLoc = By.xpath("//label[contains(text(), 'Presentación')]");
                WebElement presentacionElm = webDriverHelper.getElement(driver, presentacionLoc);
                presentacionElm.click();
                By comentarioLoc = By.xpath("//input[@placeholder=\"Escribe Aquí\"]");
                WebElement comentarioElm = webDriverHelper.getElement(driver, comentarioLoc);
                comentarioElm.sendKeys("Comentario de presentación");
                break;
            //-------Se manda a Gestionar intramitable con todas las partidas con inconsistencias-------
            case 3:
                List<WebElement> Partidas = driver.findElements(pageObjetsPq2.partidas2Loc);
                if (Partidas!=null) {
                    for (int i = 0; i < Partidas.size(); i++) {
                        WebElement partida = Partidas.get(i);
                        partida.click();
                    }
                }else {
                    throw new SkipException("No hay partidas disponibles para seleccionar");
                }
                List<WebElement> motivos = driver.findElements(pageObjetsPq2.motivosLoc);
                if (motivos!=null) {
                    for (int j = 0; j < motivos.size(); j++) {
                        WebElement motivo = motivos.get(j);
                        motivo.click();
                    }
                }else {
                    throw new SkipException("No hay motivos disponibles para seleccionar");
                }
                List<WebElement> comentarios = driver.findElements(pageObjetsPq2.comentariosLoc);
                if (comentarios!=null) {
                    for (int k = 0; k < motivos.size(); k++) {
                        WebElement comentario2Elm = comentarios.get(k);
                        comentario2Elm.sendKeys("Comentario de presentación");
                    }
                }else{
                    throw new SkipException("No hay comentarios disponibles para seleccionar");
                }
                break;
            //-------Se manda a gestionar intramitable con las partidas sin inconsistencias pero un dato de cliente incorrecto (Razón social)-------
            case 4:
                List<WebElement> datoscontacto = driver.findElements(pageObjetsPq2.datoscontactoLoc);
                if (datoscontacto!=null) {
                    WebElement razonsocial = datoscontacto.get(1);
                    razonsocial.click();
                    break;
                }else {
                    throw new SkipException("No hay datos de contacto disponibles para seleccionar");
                }
        }
    }

    public void sendforprocessing(WebDriver driver){
        WebElement BTNtramitarElm = webDriverHelper.getElement(driver, pageObjetsPq2.BTNtramitarLoc);
        if (BTNtramitarElm!=null) {
            BTNtramitarElm.click();
        }else {
            throw new SkipException("Tramitar button is not present");
        }
    }

    public void sendtogestionar(WebDriver driver) {
            WebDriverWait wait = new WebDriverWait(driver, EXPLICIT_TIMEOUT);
        WebElement BTNnotramitarElm = webDriverHelper.getElement(driver, pageObjetsPq2.BTNnotramitarLoc);
        if (BTNnotramitarElm!=null) {
            BTNnotramitarElm.click();
        }else {
            throw new SkipException("No tramitar button is not present");
        }
        wait.until(ExpectedConditions.elementToBeClickable(pageObjetsPq2.avanzarLoc));
        WebElement avanzarElm = webDriverHelper.getElement(driver, pageObjetsPq2.avanzarLoc);
        if (avanzarElm!=null) {
            avanzarElm.click();
        }else {
            throw new SkipException("Avanzar button is not present");
        }
    }

    public void avanzaratramitar(WebDriver driver){
        if (opcionR==1){
            sendforprocessing(driver);
        }else{
            sendtogestionar(driver);
        }
    }

    public void Tramitar(WebDriver driver) throws InterruptedException {
        if (!webDriverHelper.isWebElementDisplayed(driver, pageObjetsPq2.tramitarLoc)){
            WebElement menuELm = webDriverHelper.getElement(driver,pageObjetsPq2.menuLoc);
            if(menuELm!= null){
                menuELm.click();
            }
        }
        WebElement tramitarElm = webDriverHelper.getElement(driver, pageObjetsPq2.tramitarLoc);
        if (tramitarElm != null) {
            tramitarElm.click();
        }else{
            throw new SkipException("Tramitar element is not present");
        }
        WebElement buscadorElm = webDriverHelper.getElement(driver, pageObjetsPq2.buscadorLoc);
        if (buscadorElm!=null) {
            buscadorElm.sendKeys(clienteHappyPath(driver)); // Aquí debes poner el nombre del cliente que deseas buscar
        }else{
            throw new SkipException("Buscador element is not present");
        }
        Thread.sleep(2000);
        List<WebElement> clientes = webDriverHelper.getElements(driver, pageObjetsPq2.clienteLoc);
        if(clientes!= null){
            WebElement clienteElm = clientes.get(0);
            clienteElm.click();
        }else{
            throw new SkipException("Cliente element is not present");
        }
        //Thread.sleep(10000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement scrollableDiv = webDriverHelper.getElement(driver, By.xpath("//virtual-scroller[@class=\"horizontal selfScroll ng-star-inserted\"]"));
        while (!webDriverHelper.isWebElementDisplayed(driver, ordendecompra(driver))){
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft += 750;", scrollableDiv);
        }
        WebElement ordendecompraElm = webDriverHelper.getElement(driver, ordendecompra(driver));
        if (ordendecompraElm!=null) {
            ordendecompraElm.click();
        }else{
            throw new SkipException("Orden de compra element is not present");
        }
        List<WebElement> comentarios1 = driver.findElements(By.xpath("//textarea[@placeholder='Escribe Aquí' and contains(@class, 'ng-star-inserted')]"));
        if (comentarios1!=null) {
            WebElement entrega = comentarios1.get(0);
            entrega.sendKeys("Entrega el 20 de noviembre (PRUEBA AUTOMATIZACIÓN)");
        }else{
            throw new SkipException("Comentarios element is not present");
        }
        List<WebElement> comentarios2 = driver.findElements(By.xpath("//textarea[@placeholder='Escribe Aquí' and contains(@class, 'ng-star-inserted')]"));
        if (comentarios2!=null) {
            WebElement tramitacion = comentarios2.get(1);
            tramitacion.sendKeys("Tramitación el 20 de noviembre (PRUEBA AUTOMATIZACIÓN)");
        }else{
            throw new SkipException("Tramitación element is not present");
        }
    }
    public void sendOrder(WebDriver driver)throws InterruptedException {

        if (!wdp.getUrlBase().equals("https://172.24.20.17/ProquifaDotNet")) {
            WebDriverWait wait = new WebDriverWait(driver, EXPLICIT_TIMEOUT);
            Thread.sleep(1000);
            WebElement tramitarpedidoElm2 = webDriverHelper.getElement(driver, pageObjetsPq2.tramitarpedidoLoc2);
            if (tramitarpedidoElm2 != null) {
                tramitarpedidoElm2.click();
            } else {
                throw new SkipException("Tramitar pedido element is not present");
            }
            Thread.sleep(1000);
            WebElement tramitarElm2 = webDriverHelper.getElement(driver, pageObjetsPq2.tramitarLoc2);
            if (tramitarElm2 != null) {
                tramitarElm2.click();
            } else {
                throw new SkipException("Tramitar element is not present");
            }
            wait.until(ExpectedConditions.elementToBeClickable(pageObjetsPq2.comenenvioLoc));
            WebElement comenenvioElm = webDriverHelper.getElement(driver, pageObjetsPq2.comenenvioLoc);
            if (comenenvioElm != null) {
                comenenvioElm.sendKeys("Comentarios adicionales de envío (PRUEBA AUTOMATIZACIÓN)");
            } else {
                throw new SkipException("Comentarios de envío element is not present");
            }
            WebElement aceptarElm = webDriverHelper.getElement(driver, pageObjetsPq2.aceptarTLoc);
            if (aceptarElm != null) {
                aceptarElm.click();
            } else {
                throw new SkipException("Aceptar button is not present");
            }
        }else {
            System.out.println("Pedido pendiente de tramitar por ambiente de producción: " + wdp.getUrlBase());
        }
    }
    public void requisicion(WebDriver driver) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, EXPLICIT_TIMEOUT);
        WebElement buzonesElm = webDriverHelper.getElement(driver, pageObjetsPq2.buzonesLoc);
        if (buzonesElm!=null){
            buzonesElm.click();
        }else{
            throw new SkipException("Buzones element is not present");
        }
        wait.until(ExpectedConditions.elementToBeClickable(pageObjetsPq2.buscadorLoc));
        WebElement buscadorElm = webDriverHelper.getElement(driver, pageObjetsPq2.buscadorLoc);
        if (buscadorElm!=null){
            buscadorElm.sendKeys(clienteHappyPath(driver));
            buscadorElm.sendKeys(Keys.ENTER);
        }else{
            throw new SkipException("Buscador element is not present");
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageObjetsPq2.correoLoc));
        List<WebElement> correos = webDriverHelper.getElements(driver, pageObjetsPq2.correoLoc);
        WebElement correoElm = correos.get(0);
        if (correoElm!=null){
            correoElm.click();
        }else{
            throw new SkipException("Correo element is not present");
        }
        By pedidoLoc = By.id("enabledImgCheck");
        List<WebElement> opdecorreo = driver.findElements(pedidoLoc);
        WebElement pedidoElm = opdecorreo.get(1);
        if (pedidoElm!=null) {
            pedidoElm.click();
        }else{
            throw new SkipException("Pedido element is not present");
        }
        List<WebElement> archivos = driver.findElements(By.xpath("//input[@type='file']"));
        WebElement archivoElm = archivos.get(1);
        String filePath = "/Users/cristian.jacintos/Desktop/capturas/PRUEBA.pdf";
        archivoElm.sendKeys(filePath);
        By nombreOCLoc = By.xpath("//input[@placeholder=\"# Referencia\"]");
        WebElement nombreOCElm = webDriverHelper.getElement(driver, nombreOCLoc);
        nombreOCElm.sendKeys(OCHappyPath(driver));
        List<WebElement>  temp = driver.findElements(By.xpath("//input[@placeholder=\"$\"]"));
        WebElement pedElm = temp.get(1);
        pedElm.sendKeys("1000");
        List<WebElement> comemn = driver.findElements(By.xpath("//input[@placeholder=\"Comentarios\"]"));
        WebElement comenElm = comemn.get(1);
        comenElm.sendKeys("Comentario de prueba de pedido");
        By btnagreLoc = By.xpath("//button[@class=\"button active\"]");
        WebElement btnagrepedidoElm = webDriverHelper.getElement(driver, btnagreLoc);
        btnagrepedidoElm.click();
        comemn = driver.findElements(By.xpath("//input[@placeholder=\"Comentarios\"]"));
        WebElement comenrequiElm = comemn.get(2);
        comenrequiElm.sendKeys("Comentario de prueba de requisición");
        WebElement btnagrerequiElm = webDriverHelper.getElement(driver, btnagreLoc);
        btnagrerequiElm.click();

        By nombreOC = By.xpath("//span[@class=\"regular-blue\"]");
        List<WebElement> nombreOCList = driver.findElements(nombreOC);
        WebElement nameOCElm = nombreOCList.get(1);
        String nombreOCText = nameOCElm.getText();
        System.out.println(nombreOCText);
        guardarnombreOCEnJson(nombreOCText); // Guarda el nombre de la OC en el JSON
    }
    public void sendRequisition(WebDriver driver){
        By btnenviarLoc = By.xpath("//button[@class=\"button ng-tns-c168-1 active\"]");
        WebElement btnenviarElm = webDriverHelper.getElement(driver, btnenviarLoc);
        btnenviarElm.click();
    }

    public void guardarnombreOCEnJson(String OC) {
        String path = "src/test/resources/data/externalData.json";
        try {
            JSONParser parser = new JSONParser();
            JSONObject data = (JSONObject) parser.parse(new FileReader(path));
            JSONObject users = (JSONObject) data.get("HappyPath");
            JSONObject flujoUser = (JSONObject) users.get("datos");

            flujoUser.put("OC", OC); // Actualiza el folio

            // Guarda los cambios
            FileWriter writer = new FileWriter(path);
            writer.write(data.toJSONString());
            writer.flush();
            writer.close();
        } catch (IOException | org.json.simple.parser.ParseException e) {
            e.printStackTrace();
        }
    }

    public void loginEVI(WebDriver driver) {
        JSONObject EVIUser = EviUserCredentials();

        String user = EVIUser.get("userName").toString();
        String pass = EVIUser.get("password").toString();

        fillUsername(driver, user);
        fillPassword(driver, pass);
        clickLoginButton(driver);
    }

    public void loginESAC(WebDriver driver){
        JSONObject ESACUser = EsacUserCredentials();

        String user = ESACUser.get("userName").toString();
        String pass = ESACUser.get("password").toString();

        fillUsername(driver, user);
        fillPassword(driver, pass);
        clickLoginButton(driver);
    }

    public void loginCordEVI(WebDriver driver){
        JSONObject CordEVI = CordinadorEVICredentials();

        String user = CordEVI.get("userName").toString();
        String pass = CordEVI.get("password").toString();

        fillUsername(driver, user);
        fillPassword(driver, pass);
        clickLoginButton(driver);
    }

    public String clienteHappyPath(WebDriver driver){
        JSONObject data = HappyPathData();
        String cliente = data.get("cliente").toString();
        return cliente;
    }

    public String OCHappyPath(WebDriver driver){
        JSONObject data = HappyPathData();
        String OC = data.get("OC").toString();
        return OC;
    }
}

