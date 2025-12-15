package akshat.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {

	public List<HashMap<String, String>> getJSONDataToMap() throws IOException {
		
		//read json to string
		String jsonData = FileUtils.readFileToString(new File(System.getProperty("user.dir")+"//src//test//java//akshat//data//PurchaseOrder.json"),StandardCharsets.UTF_8);
		
		//Convert JSON String to Hashmap using Jackson DataBind
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String,String>> data = mapper.readValue(jsonData, new TypeReference<List<HashMap<String,String>>>(){});
		
		return data;
	}
}
