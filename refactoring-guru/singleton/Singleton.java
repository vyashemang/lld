package singleton;

public class Singleton {
    
    private static volatile Singleton instance;

    public String value;

    // private constructor
    private Singleton(String value) {
        this.value = value;
    }

    public static Singleton getInstance(String value) {
        // You can read more info DCL issues in Java here:
        // https://refactoring.guru/java-dcl-issue

        Singleton result = instance;
        if (result != null) {
            return result;
        }

        synchronized(Singleton.class) {
            if (instance == null) {
                instance = new Singleton(value);
            }
            return instance;
        }
    } 

}
