package pages.home;

import pages.factory.PageProvider;


public interface HomePage {

    static HomePage get() {
        return PageProvider.get(HomePage.class);
    }
    void validarHome();
    void ingresarfloWLogin();
}
