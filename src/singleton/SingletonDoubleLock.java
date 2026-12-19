package singleton;

public class SingletonDoubleLock {
    /*
    The volatile keyword ensures that multiple threads
    handle the uniqueInstance variable correctly when it
    is being initialized to the Singleton instance
     */
    private volatile static SingletonDoubleLock uniqueInstance;

    private SingletonDoubleLock() {}

    public static SingletonDoubleLock getInstance() {
        if (uniqueInstance == null) {
            synchronized (SingletonDoubleLock.class) {
                if (uniqueInstance == null) {
                    uniqueInstance = new SingletonDoubleLock();
                }
            }
        }
        return uniqueInstance;
    }
}
