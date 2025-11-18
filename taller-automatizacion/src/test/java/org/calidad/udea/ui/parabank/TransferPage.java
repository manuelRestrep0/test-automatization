package org.calidad.udea.ui.parabank;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class TransferPage {
    public static final Target TRANSFER_FUNDS_LINK = Target.the("Transfer Funds link")
            .located(By.linkText("Transfer Funds"));

    public static final Target AMOUNT = Target.the("amount")
            .located(By.id("amount"));

    public static final Target FROM_ACCOUNT = Target.the("from account")
            .located(By.id("fromAccountId"));

    public static final Target TO_ACCOUNT = Target.the("to account")
            .located(By.id("toAccountId"));

    public static final Target TRANSFER_BUTTON = Target.the("transfer button")
            .located(By.cssSelector("input[value='Transfer']"));

    public static final Target SUCCESS_MESSAGE = Target.the("success message")
            .located(By.xpath("//h1[contains(text(),'Transfer Complete')]"));
}
