package com.comcast.crm.generic.Fileutility;

import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;


public class JsonUtility {
	
	public String getDatafromJsonFile(String key) throws Throwable {
		FileReader file=new FileReader("./configAppdata/appcommondata.json");
		JSONParser parser=new JSONParser();
		Object obj=parser.parse(file);
		JSONObject map=(JSONObject)obj;
		String data=(String)map.get(key);
		return data;
	}

}
