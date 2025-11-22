package DataDrivenTesting;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadingDataFromJsonFile {

	public static void main(String[] args) throws IOException, ParseException {
		JSONParser json = new JSONParser();
		FileReader reader = new FileReader("./src\\test\\resources\\CommomData.json");
		Object JavaObj = json.parse(reader);
		JSONObject obj = (JSONObject)JavaObj;
		String value = obj.get("browser").toString();
		System.out.println(value);

	}

}
