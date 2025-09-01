@ProquifaWebTest @WebTesting
Feature: Envío de Pedido ProquifaNet2

  Scenario: Buzones
    Given  the EVI user is Logged in
    And the user send a requisicion
    Then the user send requisition

  Scenario: Cotizar lo Cotizable
    Given the EVI user is Logged in
    And the user go to the Cotizador and select client
    Then the user send cotization

  Scenario: Atender cierre
    Given the EVI user is Logged in
    And the user go to the AtenderCierre and select client
    Then the user establishes strategy and send

  Scenario: Junta Diaria
    Given the CordEVI user is Logged in
    And the user go to the module and select EVI and cot
   Then the user confirm strategy and send

  Scenario: Cerrar oferta
    Given the EVI user is Logged in
    And the user go to the moduleCF and continues process
    Then the user send close offer

  Scenario: Atender Promesa de Compra
    Given the EVI user is Logged in
    And the user go to the moduleAPC and continues process
    Then the user close sale whit OC

  Scenario: Pretramitar Pedido
    Given the ESAC user is Logged in
    And the user go to the module PP and continues process
    Then the user send process order

  Scenario: Tramitar pedido
    Given the ESAC user is Logged in
    And the user go to the module and select client and order
    Then the user process order


