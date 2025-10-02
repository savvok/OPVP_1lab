package src;


public interface InterfaceTable {

    void put(String key, String value);

    void get(String key);

    void update(String key, String value);

    void delete(String key);

    void containsKey(String key);

}
