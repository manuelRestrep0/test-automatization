package org.calidad.udea.ui.parabank;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class OverviewPage {

    public static final Target ACCOUNT_LINKS = Target.the("links de cuentas")
            .located(By.xpath("//table[@id='accountTable']//a"));

    public static final Target FIRST_ACCOUNT_LINK = Target.the("primer link de cuenta")
            .located(By.xpath("(//table[@id='accountTable']//a)[1]"));

    public static final Target SECOND_ACCOUNT_LINK = Target.the("segundo link de cuenta")
            .located(By.xpath("(//table[@id='accountTable']//a)[2]"));
}
