package org.calidad.udea.tasks.parabank;

import net.serenitybdd.screenplay.*;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.calidad.udea.ui.parabank.TransferPage;
import org.calidad.udea.utils.parabank.ParabankContext;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class TransferirFondos {

    public static Performable mitadDelLoan() {
        return Task.where("{0} transfiere la mitad del loan",
                IrATransferPage.ahora(),
                Enter.theValue(String.valueOf(ParabankContext.transferAmount)).into(TransferPage.AMOUNT),
                SelectFromOptions.byVisibleText(ParabankContext.checkingAccount).from(TransferPage.FROM_ACCOUNT),
                SelectFromOptions.byVisibleText(ParabankContext.savingsAccount).from(TransferPage.TO_ACCOUNT),
                Click.on(TransferPage.TRANSFER_BUTTON),
                WaitUntil.the(TransferPage.SUCCESS_MESSAGE, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
