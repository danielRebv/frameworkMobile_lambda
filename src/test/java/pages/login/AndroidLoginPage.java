package pages.login;

import core.BasePage;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class AndroidLoginPage extends BasePage implements LoginPage {


    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/nameET")
    private WebElement name;

    @AndroidFindBy(id= "com.saucelabs.mydemoapp.android:id/passwordET")
    private WebElement contrasena;

    @AndroidFindBy(accessibility = "Tap to login with given credentials")
    private WebElement loginButton;


    @Override
    public void ingresoUsuario(String user) {
        type(name,user);
    }
    @Override
    public void ingresoPassword(String password) {
        type(contrasena,password);
    }
    @Override
    public void clickLogin() {
        click(loginButton);
    }
}
