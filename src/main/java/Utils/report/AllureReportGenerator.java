package Utils.report;

import Utils.OSUtils;
import Utils.TerminalUtils;
import Utils.TimeUtils;
import Utils.logs.LogsManager;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static Utils.dataReader.PropertyReader.getProperty;
import static Utils.report.AllureConstants.HISTORY_FOLDER;
import static Utils.report.AllureConstants.RESULTS_HISTORY_FOLDER;

    public class AllureReportGenerator {


        // AllureReportGenerator.java
        public static void generateReports(boolean isSingleFile) {
            try {
                FileUtils.deleteDirectory(AllureConstants.FULL_REPORT_PATH.toFile());
                LogsManager.info("Old report deleted");
            } catch (Exception e) {
                LogsManager.info("No old report to delete");
            }

            //  relative paths — USER_DIR set in ProcessBuilder
            TerminalUtils.executeTerminalCommand(
                    "allure",
                    "generate",
                    "--output", "test-output/full-report",
                    "--history-limit", "10",
                    "test-output/allure-results"
            );
        }

        public static void openReport(String reportFileName) {
            if (!getProperty("executionType").toLowerCase().contains("local")) return;

            // allure serve — generates temp report AND opens browser automatically
            TerminalUtils.executeTerminalCommandNoWait(
                    "allure",
                    "serve",
                    "test-output/allure-results"  // ← results folder, not report folder
            );
        }
    }