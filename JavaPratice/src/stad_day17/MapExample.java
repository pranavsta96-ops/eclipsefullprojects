package stad_day17;

import java.util.HashMap;
import java.util.Map;


public class MapExample {

	public static void main(String[] args) {

		Map obj = new HashMap<String, Integer>();
		
		obj.put("Name", 1);
		
		System.out.println(obj.size());
		System.out.println(obj.containsKey("Name"));
		System.out.println(obj.containsValue(1));
	}

}
