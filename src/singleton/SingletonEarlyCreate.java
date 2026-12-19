package singleton;

public class SingletonEarlyCreate {
    private static final SingletonEarlyCreate uniqueInstance = new SingletonEarlyCreate();

    private SingletonEarlyCreate(){}

    public static SingletonEarlyCreate getUniqueInstance() {
        return uniqueInstance;
    }
}
