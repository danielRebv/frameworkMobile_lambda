package pages.login;

import pages.factory.PageProvider;

public interface LoginPage {

    static LoginPage get() {
        return PageProvider.get(LoginPage.class);
    }

    void ingresoUsuario(String user);
    void ingresoPassword(String password);
    void clickLogin();
}
