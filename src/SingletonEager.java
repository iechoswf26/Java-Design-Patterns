public class SingletonEager {
    // Instantiate new SingletonEager called eagerInstance.
    public static SingletonEager eagerInstance = new SingletonEager();

    // Create a private constructor that will only exist once.
    private SingletonEager() {

    }

    // Create a method that will return an eagerInstance.
    public static SingletonEager getEagerInstance() {
        return eagerInstance;
    }

}
