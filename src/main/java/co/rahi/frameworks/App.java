package  co.rahi.frameworks;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.io.File;
import java.io.IOException;

public class App {

    public static void main(String[] args) {
        // Initialize repository
        ExecutionContextRepository repository = new ExecutionContextRepository();
        MongoDatabase database = MongoConnection.getDatabase();
        try {

            saveData(database);

            Document foundDoc = repository.findDocumentByField("instanceId", "wf-instance-12345");
            if (foundDoc != null) {
                System.out.println("Found Document: " + foundDoc.toJson());
            }


    } catch (Exception e) {
            e.printStackTrace();
        }

        // Close MongoDB connection
        MongoConnection.close();
    }

    private static void saveData(MongoDatabase database) throws IOException {
        // Read JSON from resources
        JsonNode jsonNode = readJsonFromResources("workflow-definition.json");

        // Create Document from the JsonNode (JSON)
        Document document = Document.parse(jsonNode.toString());

        // Save the Document to MongoDB
        MongoCollection<Document> collection = database.getCollection("ExecutionContext");
        collection.insertOne(document);

        System.out.println("Data saved successfully.");
    }

    private static JsonNode readJsonFromResources(String fileName) throws IOException {
        // Use ClassLoader to read the file from resources
        File file = new File(App.class.getClassLoader().getResource(fileName).getFile());

        // Use ObjectMapper to convert JSON to JsonNode
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readTree(file);
    }
}