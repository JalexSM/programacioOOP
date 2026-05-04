package ejemplos;

import java.util.Properties;

public class AtributosMetodos {

	Properties properties = new Properties();
	
    // Constructor
    public AtributosMetodos() {
        properties.setProperty("email", "john@doe.com");
        properties.setProperty("nombre", "john");
    }
    public void mostrarInfo() {
        System.out.println(properties.getProperty("email"));
        System.out.println(properties.getProperty("nombre"));
    }
	
	
}
