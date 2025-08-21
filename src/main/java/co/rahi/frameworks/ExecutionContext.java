package co.rahi.frameworks;

import com.fasterxml.jackson.databind.JsonNode;

public class ExecutionContext {
    private String id; // MongoDB's default type for ID
    private Object jsonObject; // This will hold the entire JSON object

    public ExecutionContext() {
    }

    public ExecutionContext(String id, Object jsonObject) {
        this.id = id;
        this.jsonObject = jsonObject;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Object getJsonObject() {
        return jsonObject;
    }

    public void setJsonObject(Object jsonObject) {
        this.jsonObject = jsonObject;
    }
}