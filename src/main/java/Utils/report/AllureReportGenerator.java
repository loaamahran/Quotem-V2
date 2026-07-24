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


import Utils.TerminalUtils;
import Utils.logs.LogsManager;
import org.apache.commons.io.FileUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static Utils.dataReader.PropertyReader.getProperty;
import static Utils.report.AllureConstants.*;

public class AllureReportGenerator {

    // Tracks the PID of the last "allure open" server so it can be killed
    // before the next report is generated (Windows keeps its files locked otherwise)
    private static final Path PID_FILE =
            AllureConstants.USER_DIR.resolve("test-output/.allure-server.pid");

    // ── Kill any leftover "allure open" server from a previous run ─────
    private static void killPreviousServer() {
        try {
            if (Files.exists(PID_FILE)) {
                long pid = Long.parseLong(Files.readString(PID_FILE).trim());
                ProcessHandle.of(pid).ifPresent(ph -> {
                    if (ph.isAlive()) {
                        // kill descendants first (node.exe spawned by the allure.cmd wrapper), then the process itself
                        ph.descendants().forEach(ProcessHandle::destroyForcibly);
                        ph.destroyForcibly();
                        LogsManager.info("Killed previous Allure server (PID " + pid + ")");
                    }
                });
                Files.deleteIfExists(PID_FILE);
            }
        } catch (Exception e) {
            LogsManager.error("Error killing previous Allure server", e.getMessage());
        }
    }

    public static void generateReports(boolean isSingleFile) {
        killPreviousServer(); // free up any locked files before deleting/regenerating

        try {
            FileUtils.deleteDirectory(AllureConstants.FULL_REPORT_PATH.toFile());
            LogsManager.info("Old report deleted");
        } catch (Exception e) {
            LogsManager.info("No old report to delete");
        }

        TerminalUtils.executeTerminalCommand(
                ALLURE_EXECUTABLE,
                "generate",
                "--output", "test-output/full-report",
                "test-output/allure-results"
        );
    }

    public static void openReport(String reportFileName) {
        if (!getProperty("executionType").toLowerCase().contains("local")) return;

        Process process = TerminalUtils.executeTerminalCommandNoWait(
                ALLURE_EXECUTABLE,
                "open",
                AllureConstants.FULL_REPORT_PATH.toString()   // ← was AWESOME_REPORT_PATH
        );

        if (process != null) {
            try {
                Files.writeString(PID_FILE, String.valueOf(process.pid()));
            } catch (IOException e) {
                LogsManager.error("Error saving Allure server PID", e.getMessage());
            }
        }
    }
}
/* public class AllureReportGenerator {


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
                    "test-output/allure-results"
            );
        }

        public static void openReport(String reportFileName) {
            if (!getProperty("executionType").toLowerCase().contains("local")) return;

            // Allure 3: no "serve" command — use "open" on the already-generated report
            TerminalUtils.executeTerminalCommandNoWait(
                    "allure",
                    "open",
                    AllureConstants.AWESOME_REPORT_PATH.toString()
            );
        }
    }*/

