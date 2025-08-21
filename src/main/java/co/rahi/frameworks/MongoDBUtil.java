package co.rahi.frameworks;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;

public class MongoDBUtil {

    private static final String URI = "mongodb://localhost:27017";
    private static MongoClient client = MongoClients.create(URI);
    private static MongoDatabase database = client.getDatabase("ExecutionContextDB");

    public static MongoDatabase getMongoDatabase() {
        return database;
    }

    // Save the ExecutionContextDocument (id + JSON) to the collection
    public static void saveExecutionContext(ExecutionContext executionContextDocument) {
        MongoCollection<Document> collection = database.getCollection("ExecutionContext");
        Document doc = new Document()
                .append("id", executionContextDocument.getId())
                .append("jsonObject", executionContextDocument.getJsonObject());
        collection.insertOne(doc);
    }

    // Fetch document by ID from the collection
    public static ExecutionContext getExecutionContextById(String id) {
        MongoCollection<Document> collection = database.getCollection("ExecutionContext");
        Document doc = collection.find(new Document("id", id)).first();

        if (doc != null) {
            JsonNode jsonObject = parseJsonFromDocument(doc);
            return new ExecutionContext(id, jsonObject);
        }
        return null;
    }

    // Helper function to convert MongoDB document to JSON (JsonNode)
    private static JsonNode parseJsonFromDocument(Document doc) {
        try {
            String jsonString = doc.getString("jsonObject");
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.readTree(jsonString);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
