package Utils;

public class OSUtils {
    //Most time we need to know the OS type to set allure results which is different in OS types
    public enum OSType {
        Windows, MacOS, Linux, Other
    }

    public static OSType getOperatingSystemType() {
        String osName = System.getProperty("os.name").toLowerCase();
        if (osName.contains("win")) {
            return OSType.Windows;
        } else if (osName.contains("mac")) {
            return OSType.MacOS;
        } else if (osName.contains("nix") || osName.contains("nux") || osName.contains("aix")) {
            return OSType.Linux;
        } else {
            return OSType.Other;
        }
    }
}