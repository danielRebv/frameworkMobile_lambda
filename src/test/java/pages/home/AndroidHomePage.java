package pages.home;

import core.BasePage;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class AndroidHomePage extends BasePage implements HomePage {

    @AndroidFindBy(accessibility = "View menu")
    private WebElement menu;
    @AndroidFindBy(accessibility = "Login Menu Item")
    private WebElement btnLogin;


    @Override
    public void validarHome() {
        click(menu);
    }

    @Override
    public void ingresarfloWLogin() {
        click(btnLogin);
    }
}
