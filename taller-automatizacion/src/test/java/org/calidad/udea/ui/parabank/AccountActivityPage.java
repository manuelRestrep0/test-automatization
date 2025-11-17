package org.calidad.udea.ui.parabank;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class AccountActivityPage {

    public static final Target DEBIT_TRANSACTION = Target.the("debit transaction")
            .located(By.xpath("//table[@id='transactionTable']//tr[td[contains(text(),'Debit')]]"));
}
