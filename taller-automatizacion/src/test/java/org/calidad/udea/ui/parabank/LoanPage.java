package org.calidad.udea.ui.parabank;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoanPage {
    public static final Target REQUEST_LOAN_LINK = Target.the("request loan link")
            .located(By.linkText("Request Loan"));

    public static final Target LOAN_AMOUNT = Target.the("loan amount")
            .located(By.id("amount"));

    public static final Target DOWN_PAYMENT = Target.the("down payment")
            .located(By.id("downPayment"));

    public static final Target FROM_ACCOUNT = Target.the("from account")
            .located(By.id("fromAccountId"));

    public static final Target APPLY_BUTTON = Target.the("apply button")
            .located(By.cssSelector("input[value='Apply Now']"));

    public static final Target APPROVED_MESSAGE = Target.the("approved message")
            .located(By.xpath("//p[contains(text(),'approved')]"));
}
