/*package Utils.report;

import Utils.dataReader.PropertyReader;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

public class AllureConstants {
/**Some constants related to allure report can be added here, for example:
    public static final String ALLURE_RESULTS_DIR = "allure-results";
    public static final String ALLURE_REPORT_DIR = "allure-report";
 Paths will be static final
Insteaf of allure constants can be added through
 allure.properties then use from property reader**/
//Paths > final - static
/*public static final Path USER_DIR = Paths.get(PropertyReader.getProperty("user.dir"), File.separator);
    public static final Path USER_HOME = Paths.get(PropertyReader.getProperty("user.home"), File.separator);

    public static final Path RESULTS_FOLDER = Paths.get(String.valueOf(USER_DIR),"test-output", "allure-results",File.separator);
    public static final Path REPORT_PATH = Paths.get(String.valueOf(USER_DIR),"test-output", "reports",File.separator); //single report .html
    public static final Path FULL_REPORT_PATH = Paths.get(String.valueOf(USER_DIR),"test-output", "full-report",File.separator);

    public static final Path HISTORY_FOLDER= Paths.get(FULL_REPORT_PATH.toString(), "history", File.separator); //after allure generate
    public static final Path RESULTS_HISTORY_FOLDER= Paths.get(RESULTS_FOLDER.toString(), "history", File.separator); // copy generated history to it

    public static final String INDEX_HTML = "index.html";
    public static final String REPORT_PREFIX = "AllureReport_"; //timestamp
    public static final String REPORT_EXTENSION = ".html";

    public static final String ALLURE_ZIP_BASE_URL = "https://repo.maven.apache.org/maven2/io/qameta/allure/allure-commandline/";

    public static final Path EXTRACTION_DIR = Paths.get(String.valueOf(USER_HOME),".m2/repository/allure",File.separator);
}*/

package Utils.report;

import Utils.OSUtils;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

public class AllureConstants {

    //  JVM system properties — always available, no PropertyReader needed
    public static final Path USER_DIR  = Paths.get(System.getProperty("user.dir"));
    public static final Path USER_HOME = Paths.get(System.getProperty("user.home"));

    //  All paths built from USER_DIR — no null risk
    public static final Path RESULTS_FOLDER         = USER_DIR.resolve("test-output/allure-results");
    public static final Path REPORT_PATH            = USER_DIR.resolve("test-output/reports");
    public static final Path FULL_REPORT_PATH = USER_DIR.resolve("test-output/full-report");

    public static final Path HISTORY_FOLDER         = FULL_REPORT_PATH.resolve("history");
    public static final Path RESULTS_HISTORY_FOLDER = RESULTS_FOLDER.resolve("history");
    public static final Path AWESOME_REPORT_PATH = FULL_REPORT_PATH.resolve("awesome"); // ← add
    public static final String INDEX_HTML       = "index.html";
    public static final String REPORT_PREFIX    = "AllureReport_";
    public static final String REPORT_EXTENSION = ".html";
    static final String ALLURE_EXECUTABLE = "C:\\Users\\DELL\\AppData\\Roaming\\npm\\allure.cmd";

    public static final String ALLURE_ZIP_BASE_URL = "https://repo.maven.apache.org/maven2/io/qameta/allure/allure-commandline/";
    public static final Path   EXTRACTION_DIR      = USER_HOME.resolve(".m2/repository/allure");
}