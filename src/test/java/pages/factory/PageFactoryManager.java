package pages.factory;

import config.ExecutionConfig;
import pages.home.AndroidHomePage;
import pages.home.HomePage;
import pages.home.IOSHomePage;
import pages.login.*;

public class PageFactoryManager {

    private static boolean isAndroid() {
        return ExecutionConfig.getPlatform().equalsIgnoreCase("Android");
    }

    public static LoginPage getLoginPage() {
        return isAndroid()
                ? new AndroidLoginPage()
                : new IOSLoginPage();
    }

    public static HomePage getHomePage() {
        return isAndroid()
                ? new AndroidHomePage()
                : new IOSHomePage();
    }

}