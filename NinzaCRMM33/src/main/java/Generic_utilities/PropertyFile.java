package Generic_utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFile {

	public String toReadDataFromPropertyFile(String keys) throws IOException{
		FileInputStream fis = new FileInputStream("./src\\test\\resources\\Ninza.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String value = prop.getProperty(keys);
		return value;
		

	}

}
