package org.calidad.udea.tasks.parabank;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static org.calidad.udea.ui.parabank.LoanPage.REQUEST_LOAN_LINK;

public class IrAPaginaLoan {

    public static Task ahora() {
        return Task.where("{0} navega a la pagina Request Loan",
                Click.on(REQUEST_LOAN_LINK)
        );
    }
}
