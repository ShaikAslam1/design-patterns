package singleton;

// Dealing with multithreading
public class SingletonMultiThreading {

    private static SingletonMultiThreading instance;

    private SingletonMultiThreading(){}

    /*
    By adding the synchronized keyword to
    getInstance(), we force every thread to
    wait its turn before it can enter the
    method. That is, no two threads may
    enter the method at the same time.
     */
    public static synchronized SingletonMultiThreading getInstance(){
        if(instance == null){
            instance = new SingletonMultiThreading();
        }
        return instance;
    }
}
