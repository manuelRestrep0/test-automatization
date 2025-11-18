package org.calidad.udea.tasks.parabank;

import net.serenitybdd.screenplay.*;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.calidad.udea.ui.parabank.LoanPage;
import org.calidad.udea.utils.parabank.ParabankContext;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SolicitarLoan {

    public static Performable ahora() {
        return Task.where("{0} solicita un loan",
                IrAPaginaLoan.ahora(),
                Enter.theValue(String.valueOf(ParabankContext.loanAmount)).into(LoanPage.LOAN_AMOUNT),
                Enter.theValue("100").into(LoanPage.DOWN_PAYMENT),
                SelectFromOptions.byIndex(0).from(LoanPage.FROM_ACCOUNT),
                Click.on(LoanPage.APPLY_BUTTON),
                WaitUntil.the(LoanPage.APPROVED_MESSAGE, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
