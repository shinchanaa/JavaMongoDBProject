package co.rahi.frameworks;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoConnection {

    private static MongoClient mongoClient;
    private static MongoDatabase database;

    // MongoDB connection URI and database name
    private static final String URI = "mongodb://localhost:27017";
    private static final String DB_NAME = "ExecutionContextDB";

    static {
        // Establish connection to MongoDB
        mongoClient = MongoClients.create(URI);
        database = mongoClient.getDatabase(DB_NAME);
    }

    // Return MongoDB database instance
    public static MongoDatabase getDatabase() {
        return database;
    }

    // Close connection when done
    public static void close() {
        if (mongoClient != null) {
            mongoClient.close();
        }
    }
}