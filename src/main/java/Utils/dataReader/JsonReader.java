package Utils.dataReader;



import com.jayway.jsonpath.JsonPath;
//import io.qameta.allure.internal.shadowed.jackson.core.JsonParser;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;;

public class  JsonReader {


    public final static String TEST_DATA_PATH = "src/test/resources/test-data/";
    static String jsonReader;
    String jsonFileName;

    public JsonReader(String jsonFileName) {
        this.jsonFileName = jsonFileName;
        try {
            JSONObject data = (JSONObject) new JSONParser().parse(new FileReader(TEST_DATA_PATH + jsonFileName + ".json"));
            jsonReader = data.toJSONString();
        } catch (Exception e) {
           // LogUtils.error(e.getMessage());
            System.out.println("Unable to find file");
        }
    }

    //TODO: Read any field from json file
    public static String getJsonData(String fieldName) {

        try {
          return JsonPath.read(jsonReader, fieldName);
        } catch (Exception e) {
            System.out.println("Unable to read file");
        return "";
        }

    }

}