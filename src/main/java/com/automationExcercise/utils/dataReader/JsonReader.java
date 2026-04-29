package com.automationExcercise.utils.dataReader;

import com.automationExcercise.utils.logs.LogsManager;
import com.jayway.jsonpath.JsonPath;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;

public class JsonReader {
    private final String TEST_DATA_PATH = "src/test/resources/test-data/";
    String jsonReader;
    String jsonFileName;

    public JsonReader(String jsonFileName) {
        this.jsonFileName = jsonFileName;
        try {
            // Parsing the JSON file from the defined test data path
            Object data = new JSONParser().parse(new FileReader(TEST_DATA_PATH + jsonFileName+".json"));
            JSONObject jsonObject = (JSONObject) data;
            jsonReader = jsonObject.toJSONString();
        } catch (Exception e) {
            LogsManager.error("Error reading json file: " + jsonFileName + " " + e.getMessage());
            jsonReader = "{}"; // Initialize to an empty JSON object to avoid null pointer exceptions
        }
    }

    public String getJsonData(String jsonPath) {
        try {
            // Using JsonPath to read specific values (e.g., "user.username")
            return JsonPath.read(jsonReader, jsonPath);
        } catch (Exception e) {
            LogsManager.error("Error reading json file for path: " + jsonPath + " " + e.getMessage());
            return "";
        }
    }
}
