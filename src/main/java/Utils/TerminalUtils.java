package Utils;

import Utils.logs.LogsManager;
import Utils.report.AllureConstants;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TerminalUtils {



            // ── Shared helper — builds command for OS ──────
            private static ProcessBuilder buildProcess(String... commandParts) {
                if (System.getProperty("os.name").toLowerCase().contains("win")) {
                    List<String> full = new ArrayList<>();
                    full.add("cmd");
                    full.add("/c");
                    full.addAll(List.of(commandParts));
                    return new ProcessBuilder(full);
                }
                return new ProcessBuilder(commandParts);
            }

            // ── Blocking — waits for command to finish ─────
            public static void executeTerminalCommand(String... commandParts) {
                try {
                    LogsManager.info("Executing: " + String.join(" ", commandParts));
                    ProcessBuilder pb = buildProcess(commandParts);
                    pb.directory(AllureConstants.USER_DIR.toFile());
                    pb.inheritIO();
                    int exitCode = pb.start().waitFor();
                    if (exitCode != 0) {
                        LogsManager.error("Command failed with exit code: " + exitCode);
                    } else {
                        LogsManager.info("Command succeeded");
                    }
                } catch (IOException | InterruptedException e) {
                    LogsManager.error("Failed to execute: " +
                            String.join(" ", commandParts), e.getMessage());
                }
            }

            // ── Non-blocking — fire and forget ────────────
            /*public static void executeTerminalCommandNoWait(String... commandParts) {
                try {
                    LogsManager.info("Executing (no wait): " + String.join(" ", commandParts));
                    ProcessBuilder pb = buildProcess(commandParts);
                    pb.directory(AllureConstants.USER_DIR.toFile());
                    pb.inheritIO();
                    pb.start(); // ← no waitFor()
                } catch (IOException e) {
                    LogsManager.error("Failed to execute: " +
                            String.join(" ", commandParts), e.getMessage());
                }
            }*/
            // ── Non-blocking — fire and forget, returns the Process so caller can track its PID ──
            public static Process executeTerminalCommandNoWait(String... commandParts) {
                try {
                    LogsManager.info("Executing (no wait): " + String.join(" ", commandParts));
                    ProcessBuilder pb = buildProcess(commandParts);
                    pb.directory(AllureConstants.USER_DIR.toFile());
                    pb.inheritIO();
                    return pb.start();
                } catch (IOException e) {
                    LogsManager.error("Failed to execute: " +
                            String.join(" ", commandParts), e.getMessage());
                    return null;
                }
            }
        }