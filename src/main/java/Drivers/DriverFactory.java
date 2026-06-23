package Drivers;


public class DriverFactory {

    private DriverFactory() {}

    public static AbstractDriver getDriver(String browserName) {
        return switch (browserName.toLowerCase().trim()) {
            case "chrome"  -> new ChromeFactory();
            case "firefox" -> new FirefoxFactory();
            case "edge"    -> new EdgeFactory();
            default -> throw new IllegalArgumentException(
                    "Unsupported browser: [" + browserName + "] " +
                            "Valid options: chrome, firefox, edge"
            );
        };
    }
}