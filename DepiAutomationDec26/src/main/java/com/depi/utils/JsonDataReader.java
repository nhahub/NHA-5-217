package com.depi.utils;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Loads JSON test data from the classpath (src/test/resources). */
public class JsonDataReader {
    private final JsonObject root;

    public JsonDataReader(String resourcePath) {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(resourcePath)) {
            if (in == null) throw new IllegalStateException("Test data not found: " + resourcePath);
            root = JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    public String getString(String section, String key) {
        return root.getAsJsonObject(section).get(key).getAsString();
    }

    public String getString(String key) {
        return root.get(key).getAsString();
    }

    public int getInt(String key) {
        return root.get(key).getAsInt();
    }

    public List<String> getStringList(String key) {
        List<String> list = new ArrayList<>();
        root.getAsJsonArray(key).forEach(e -> list.add(e.getAsString()));
        return list;
    }

    /** Converts an array of objects to Object[][] (one Map per row) for a TestNG DataProvider. */
    public Object[][] getRows(String key) {
        JsonArray arr = root.getAsJsonArray(key);
        Object[][] rows = new Object[arr.size()][1];
        for (int i = 0; i < arr.size(); i++) {
            Map<String, String> row = new LinkedHashMap<>();
            for (Map.Entry<String, JsonElement> e : arr.get(i).getAsJsonObject().entrySet()) {
                row.put(e.getKey(), e.getValue().getAsString());
            }
            rows[i][0] = row;
        }
        return rows;
    }
}
