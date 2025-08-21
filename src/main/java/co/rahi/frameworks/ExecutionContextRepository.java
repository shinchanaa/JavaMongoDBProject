package co.rahi.frameworks;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class ExecutionContextRepository {

    private MongoCollection<Document> collection;

    public ExecutionContextRepository() {
        // Get the MongoDB collection
        MongoDatabase database = MongoConnection.getDatabase();
        this.collection = database.getCollection("ExecutionContext");
    }

    // Method to save an entire JSON document
    public void saveDocument(Document document) {
        collection.insertOne(document);
    }

    // Method to retrieve all documents
    public List<Document> getAllDocuments() {
        List<Document> documents = new ArrayList<>();
        collection.find().into(documents);
        return documents;
    }

    // Method to find document by field (for example, by id)
    public Document findDocumentByField(String field, String value) {
        return collection.find(new Document(field, value)).first();
    }
}
