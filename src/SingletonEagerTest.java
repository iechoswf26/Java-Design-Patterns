public class SingletonEagerTest {

    // Instantiate a couple of instances of eagerInstance and retrieve them using the getEagerInstance() method.

    public static void main(String[] args) {
        SingletonEager eagerInstance1 = SingletonEager.getEagerInstance();
        SingletonEager eagerInstance2 = SingletonEager.getEagerInstance();

        // Print out each instance of eagerInstance.
        System.out.println(eagerInstance1);
        System.out.println(eagerInstance2);
    }

}
