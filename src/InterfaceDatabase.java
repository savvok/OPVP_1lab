package src;
import java.nio.file.Path;

public interface InterfaceDatabase {
    
    void createTable(String tableName);

    void getTable(String tableName);

    void dropTable(String tableName);

    void saveToFile(Path filePath);

    void loadFromFile(Path filePath);
}
