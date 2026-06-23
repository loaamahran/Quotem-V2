package Utils;

import Utils.dataReader.PropertyReader;
import Utils.logs.LogsManager;

import java.io.File;
import java.io.IOException;

import static org.apache.commons.io.FileUtils.copyFile;

public class FileUtils {
    private static final String USER_DIR = PropertyReader.getProperty("user.dir") + File.separator;

//TODO:Renaming
public static void renameFile(String oldName,String newName){
try {
    var targetFile = new File(oldName);
    String targetDirectory = targetFile.getParentFile().getAbsolutePath();
    File newFile = new File(targetDirectory + File.separator + newName);
    if (!targetFile.getPath().equals(newFile.getPath())) {
        copyFile(targetFile, newFile);
        org.apache.commons.io.FileUtils.deleteQuietly(targetFile);
        LogsManager.info("Target File Path: \"" + oldName + "\", file was renamed to \"" + newName + "\".");
    } else {
        LogsManager.info(("Target File Path: \"" + oldName + "\", already has the desired name \"" + newName + "\"."));
    }
}
catch (Exception e){
    LogsManager.error("Failed to rename file:"+e.getMessage());
}

}
    //TODO:Creating Directory
    public static void createDirectory(String path) {
        try {
            File file = new File(USER_DIR + path);
            if (!file.exists()) {
                if (file.mkdirs()) {
                    LogsManager.info("Directory created successfully: ", path);
                }
            }
        } catch (Exception e) {
            LogsManager.error("Failed tp create directory:", e.getMessage());
        }
    }

    //TODO:Cleaning Directory
    public static void cleanDirectory(File file) {
        try {
            org.apache.commons.io.FileUtils.deleteQuietly(file);
        } catch (Exception e) {
            LogsManager.error("Failed to delete directory: ", e.getMessage());
        }

    }
    //TODO:Force Delete
    public static void forceDelete(File file) {
        try {
            org.apache.commons.io.FileUtils.forceDeleteOnExit(file);
            LogsManager.info("File deleted: " + file.getAbsolutePath());
        } catch (IOException e) {
            LogsManager.error("Failed to delete file: " + file.getAbsolutePath(), e.getMessage());
        }
    }
    //TODO:Check if the file exists
    public static boolean isFileExists( String fileName) {
        String filePath = USER_DIR + "/src/test/resources/downloads/" ;
        File file = new File(filePath+ fileName);
        return file.exists();
    }
    public static void archiveFile(String filePath) {
        try {
            File file = new File(filePath);
            if (!file.exists()) return; // first run — nothing to archive

            String parentDir  = file.getParentFile().getAbsolutePath();
            String baseName   = "logs";
            String extension  = ".log";
            String timestamp  = TimeUtils.getTimestamp(); // 2026-06-08_03-16-12
            String archivedName = baseName + "_" + timestamp + extension;

            File archivedFile = new File(parentDir + File.separator + archivedName);
            copyFile(file, archivedFile);
            org.apache.commons.io.FileUtils.deleteQuietly(file);

            LogsManager.info("Log archived as: " + archivedName);
        } catch (Exception e) {
            LogsManager.error("Failed to archive file: " + filePath, e.getMessage());
        }
    }
    public static void deleteOldLogs(String logsPath, int keepDays) {
        try {
            File logsDir = new File(logsPath);
            if (!logsDir.exists()) return;

            // Calculate cutoff — anything older than keepDays gets deleted
            long cutoffTime = System.currentTimeMillis()
                    - ((long) keepDays * 24 * 60 * 60 * 1000);

            File[] oldLogs = logsDir.listFiles(file ->
                    file.getName().startsWith("logs_") &&  // only archived files
                            file.getName().endsWith(".log") &&      // only log files
                            file.lastModified() < cutoffTime        // older than 7 days
            );

            if (oldLogs != null) {
                for (File old : oldLogs) {
                    org.apache.commons.io.FileUtils.deleteQuietly(old);
                    LogsManager.info("Deleted old log: " + old.getName());
                }
            }
        } catch (Exception e) {
            LogsManager.error("Failed to delete old logs", e.getMessage());
        }
    }
}