package SeleniumSingleton;

	
import java.io.Serializable;

public class SingletonSerializable implements Serializable {

	    // 1. Private static instance
	    private static SingletonSerializable instance = new SingletonSerializable();

	    // 2. Private constructor to prevent direct instantiation
	    private SingletonSerializable() {}

	    // 3. Public method to provide access to the instance
	    public static SingletonSerializable getInstance() {
	        return instance;
	    }

	    /**
	     * 4. The readResolve method is used to prevent the creation of a 
	     * new object during the deserialization process.
	     * It returns the existing instance, ensuring hash codes remain identical [3-5].
	     */
	    protected Object readResolve() {
	        return getInstance();
	    }
	}
	
