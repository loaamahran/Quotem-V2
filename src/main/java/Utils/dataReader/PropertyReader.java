package Utils.dataReader;

import Utils.logs.LogsManager;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.FileInputStream;
import java.util.Collection;
import java.util.Properties;

public class PropertyReader {;



/**Load properties Function to load all data exists on .properties
fiels into system properties
 Always called into listeners on execution start*/
public static Properties loadProperties()
{
    try {Properties properties=new Properties();
        Collection<File>propertiesFiles;
        //get all files with properties files
        propertiesFiles= FileUtils.listFiles(new File("src/main/resources"),
                new String[]{"properties"},true);
propertiesFiles.forEach(file -> {

    try {
        properties.load(new FileInputStream(file));
    } catch (Exception e){
        LogsManager.error("Error loading properties from file: " + file.getName() + " - " + e.getMessage());
    }




properties.putAll(System.getProperties());
System.getProperties().putAll(properties);


});
return properties;}
    catch (Exception e){
        LogsManager.error("Error loading properties: " + e.getMessage());
return null;
    }
    }
    /**Don't need to specify property come from what file
     Just get key and search in all files .properties and find the key
     No need to get the file**/
public  static String getProperty(String key) {
    try {
        return System.getProperty(key);
    } catch (Exception e) {
        LogsManager.error("Error getting property: " + key + " - " + e.getMessage());
        return "";
    }
}}

