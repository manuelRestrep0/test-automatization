package org.calidad.udea.tasks.parabank;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static org.calidad.udea.ui.parabank.TransferPage.TRANSFER_FUNDS_LINK;

public class IrATransferPage {

    public static Task ahora() {
        return Task.where("{0} navega a Transfer Funds",
                Click.on(TRANSFER_FUNDS_LINK)
        );
    }
}
