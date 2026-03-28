package stepsdefinitions;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.home.HomePage;
import pages.login.LoginPage;


public class LoginSteps {



    @Given("el usuario abre la app")
    public void abrirApp(){
    }

    @When("se dirige al login")
    public void seDirigeAlLogin() {
        HomePage.get().validarHome();
        HomePage.get().ingresarfloWLogin();


    }
    @Then("realiza el login con {string} y {string}")
    public void realizaElLoginConY(String user, String pass) {
        LoginPage.get().ingresoUsuario(user);
        LoginPage.get().ingresoPassword(pass);
        LoginPage.get().clickLogin();

    }
}
