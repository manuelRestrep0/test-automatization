package org.calidad.udea.tasks.parabank;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.core.pages.WebElementFacade;
import org.calidad.udea.ui.parabank.OverviewPage;
import org.calidad.udea.utils.parabank.ParabankContext;

import java.util.List;
import java.util.stream.Collectors;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CapturarCuentas {

    public static Performable ahora() {
        return Task.where("{0} captura los numeros de cuenta",
                actor -> {

                    WaitUntil.the(OverviewPage.FIRST_ACCOUNT_LINK, isVisible())
                            .forNoMoreThan(15).seconds();

                    List<WebElementFacade> links =
                            OverviewPage.ACCOUNT_LINKS.resolveAllFor(actor);

                    if (links == null || links.isEmpty()) {
                        throw new IllegalStateException("No se encontraron cuentas en Accounts Overview.");
                    }

                    List<String> cuentas =
                            links.stream().map(WebElementFacade::getText).collect(Collectors.toList());

                    if (cuentas.size() < 2) {
                        throw new IllegalStateException("No se encontraron al menos 2 cuentas. Lista actual: " + cuentas);
                    }

                    ParabankContext.checkingAccount = cuentas.get(0).trim();
                    ParabankContext.savingsAccount = cuentas.get(1).trim();

                    System.out.println("CHECKING: " + ParabankContext.checkingAccount);
                    System.out.println("SAVINGS: " + ParabankContext.savingsAccount);
                }
        );
    }
}
