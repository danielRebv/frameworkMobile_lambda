package pages.factory;

import config.ExecutionConfig;

public class PageProvider {

    public static <T> T get(Class<T> pageClass) {

        String platform = ExecutionConfig.getPlatform();

        try {
            String className;

            if (platform.equalsIgnoreCase("Android")) {
                className = pageClass.getPackageName()
                        + ".Android" + pageClass.getSimpleName();
            } else {
                className = pageClass.getPackageName()
                        + ".IOS" + pageClass.getSimpleName();
            }

            return pageClass.cast(
                    Class.forName(className)
                            .getDeclaredConstructor()
                            .newInstance()
            );

        } catch (Exception e) {
            throw new RuntimeException("Error creando page: " + pageClass.getSimpleName(), e);
        }
    }
}