package myProject.web.PageObjects;

import org.openqa.selenium.By;

public class PageObjetsPq2 {

    public By usernameLoc = By.cssSelector("input[formcontrolname='username']");                                                                         // Localiza recuadro de username
    public By passwordLoc = By.cssSelector("input[formcontrolname='password']");                                                                         // Localiza recuadro de password
    public By loginBtnLoc = By.xpath("//button[@type='submit']");
    //-----------------------------COTIZAR LO COTIZABLE-----------------------------
    public By menuLoc = By.xpath("//div[contains(@class, 'hamburgerMenu')]");
    public By cotizarLoc = By.xpath("//label[contains(text(), 'Cotizar lo cotizable')]");
    public By buscadorLoc = By.id("search-input");
    public By clienteLoc = By.xpath("//div[@class=\"number\"]");
    public By nuevacotLoc = By.xpath("//label[contains(@class, 'pqf-card-status') and contains(text(), 'Nueva')]");
    public By searchLoc = By.cssSelector("input[id='search-input']");
    public By firstsearchLoc = By.xpath("//label[@class='ng-star-inserted' and text()='1']");                                                   // Localiza cuadro del producto buscado
    public By agregaLoc = By.xpath("//button[normalize-space(text())='Agregar al carrito']");
    public By carritoLoc = By.xpath("//img[@src=\"assets/Images/quotation/cart.svg\"]");
    public By rutalocalLoc = By.xpath("//span[contains(text(), 'Local')]");                                                 //revisar
    public By locationLoc = By.xpath("//div[@data-test=\"dropComponent\"]");
    public By direccionLoc = By.xpath("//label[@class='option-name' and contains(text(),'C.P')]");
    //Localizador de ruta foranea
    public By rutaforaneaLoc = By.xpath("//label[.//span[text()='Foráneo']]");                                               //revisar
    // Localizador del botón de enviar cotización
    public By btnsendCotLoc = By.cssSelector("button[class=\"send ng-star-inserted\"]");
    // Localizador del botón de enviar pdf
    public By btnprevPdfLoc = By.cssSelector("button[ng-reflect-ng-class=\"active\"]");
    // Localizador del segundo botón de enviar pdf
    public By btnsendmailCotLoc = By.xpath("//button[normalize-space(text())='Enviar']");
    //Localizador de botón "Configurar flete"
    public By btnconfigfleteLoc = By.xpath("//label[contains(text(), 'Configurar')]");
    //Localiza flecha para ver opciones de flete foraneo
    public By fleteultimamillaLoc = By.id("FlechaDerVerde");
    //Localiza primer opción de flete foraneo
    public By DHLfleteLoc = By.xpath("//label[.//span[normalize-space()='Flete Foráneo Nacional (DHL)']]");
    //Localiza botón de aceptar flete
    public By btnaceptar = By.xpath("//button[label[normalize-space()='Aceptar']]");

    public  By dataclienteLoc = By.xpath("//div[@class='data-bottom']//label//span");

//----------------------Atender Cierre----------------------
    public By acierreLoc = By.xpath("//label[contains(text(), 'Atender cierre')]");
    public By opcstrategyLoc = By.xpath("//img[contains(@class, 'arrow')]");
    public By strategyLoc = By.xpath("//label[text()=' Ofensiva ']");
    public By tacticLoc = By.xpath("//label[normalize-space(text())='Venta Por Valor']");
    public By commentLoc = By.xpath("//textarea[@placeholder='Escribe Aquí']");
    public  By btnacceptLoc = By.xpath("//button[text()='Aceptar']");
    public By establishLoc = By.xpath("//button[normalize-space(text())='Establecer']");
    //----------------------Junta diaria----------------------
    public By juntaLoc = By.xpath("//label[contains(text(), 'Junta diaria')]");
    public By opclienteLoc = By.xpath("//div[@class='lupa' and @style='background: rgb(0, 136, 148);']");
    public By publicarLoc = By.xpath("//button[@class='enable' and normalize-space(text())='Publicar']");
    public By btnpublicarLoc = By.xpath("//button[@class=\"enable\"]");
    //----------------------Cerrar Oferta----------------------
    public By cOfertaLoc = By.xpath("//label[contains(text(), 'Cerrar oferta')]");
    public  By opcionesdeLoc = By.xpath("//div[@class=\"item ng-star-inserted\"]");
    public  By atrasLoc = By.xpath("//img[@alt=\"back\"]");                                                                         //revisar
    public By btnresumirLoc = By.xpath("//button[contains(text(), 'Resumir')]");
    public By pestanapromesaLoc = By.xpath("//label[@class='title' and contains(text(), 'PROMESA DE COMPRA')]");
    public By partidasLoc = By.xpath("//img[@id=\"enabledImgCheck\"]");
    public By fechaLoc = By.xpath("//img[@src=\"assets/Images/calendar-ocean.svg\"]");
    public  By siguienteLoc = By.xpath("//img[@src=\"assets/Images/arrows/arrow-calendar-right.svg\"]");
    public By diaLoc = By.xpath("//span[contains(text(), '24')]");
    public By comentLoc = By.xpath("//input[@placeholder=\"Escribe Aquí\"]");
    public By BpromesaLoc = By.xpath("//button[normalize-space(text())='Promesa de Compra']");
    public By regresarLoc = By.xpath("//button[text()='Regresar']");
    public By verresumenCOLoc = By.xpath("//button[contains(@class, 'see-resume') and contains(text(), 'Ver resumen')]");
    public By aceptarLoc = By.xpath("//button[normalize-space(text())='Aceptar']");
    //----------------------Atender Promesa de Compra----------------------
    public By promesaLoc = By.xpath("//label[contains(text(), 'Atender promesa de compra')]");
    public By buscarOC = By.xpath("//input[@placeholder=\"#OC\"]");
    public By chkpartidas = By.xpath("//img[@src=\"assets/img/check1.svg\"]");
    public By btnagregarresumenLoc = By.xpath("//button[contains(@class, 'small ng-star-inserted active') and contains(text(), 'Agregar a resumen')]");
    public By verresumenAPCLoc = By.xpath("//button[contains(@class, 'ng-star-inserted active') and contains(text(), 'Ver resumen')]");
    public By cerrarOfertaLoc = By.xpath("//button[contains(@class, 'big ng-star-inserted active') and contains(text(), 'Cerrar venta')]");
//----------------------Pretramitar Pedido----------------------
    public By pretramitarLoc = By.xpath("//label[contains(text(), 'Pretramitar pedido')]");
    public By BTNtramitarLoc = By.xpath("//button[contains(@class, 'btnActive-process') and contains(text(), 'Tramitar')]");
    public By BTNnotramitarLoc = By.xpath("//button[contains(@class, 'btnActive') and contains(text(), 'No tramitable')]");
    public By avanzarLoc = By.xpath("//button[contains(@class, 'btnOk') and contains(text(), 'Aceptar')]");
    public By partidas2Loc = By.xpath("//img[@src=\"assets/Images/pre-processing/disable.svg\"]");
    public By motivosLoc = By.xpath("//label[contains(text(), 'Presentación')]");
    public By comentariosLoc = By.xpath("//input[@placeholder=\"Escribe Aquí\"]");
    public By datoscontactoLoc = By.xpath("//img[@src=\"assets/Images/pre-processing/disable_gray.svg\"]");
    //----------------------Tramitar Pedido----------------------
    public By tramitarLoc = By.xpath("//label[contains(text(), 'Tramitar pedido')]");
    public By tramitarpedidoLoc2 = By.xpath("//button[@class='active ng-star-inserted' and text()='Tramitar Pedido']");
    public By tramitarLoc2 = By.xpath("//button[@class='process active' and text()='Tramitar']");
    public By comenenvioLoc = By.xpath("//textarea[@placeholder=\"Comentarios Adicionales\"]");
    public By aceptarTLoc = By.xpath("//button[contains(text(), 'Enviar') and contains(@class, 'btn-enable')]");








    public By catClientesLoc = By.xpath("//div[@class=\"content-submenu-option\"]//label[contains(text(), 'Clientes')]");
    public By catalogoLoc = By.xpath("//div[@class=\"titleOption\"]//label[contains(text(), 'Catálogos')]");
    public By clientebusLoc = By.xpath("//div[@class=\"agent\"]");
    public By cobrosLoc = By.id("option_4");
    public By btneditarLoc = By.xpath("//button[text()='Editar']"); // Localiza botón editar
    public By condicionesdropLoc = By.xpath("//label[contains(text(), ' Condiciones de Pago')]/following::div[@data-test=\"dropComponent\"][1]"); // Localiza cuadro de selección de condiciones
    public By prepagoLoc = By.xpath("//label[@class='option-name' and contains(text(), 'PREPAGO')]"); // Localiza opción de prepago
    public By guardarLoc = By.xpath("//button[@class=\"enable\"]"); // Localiza botón guardar
    public By pendientesLoc = By.xpath("//div[@class=\"titleOption\"]//label[contains(text(), 'Pendientes')]");
    public By buzonesLoc = By.xpath("//div[@class=\"title\" ]//label[contains(text(), 'Buzones')]");
    public By correoLoc = By.xpath("//div[contains(@class,'mail-item')]");


}
