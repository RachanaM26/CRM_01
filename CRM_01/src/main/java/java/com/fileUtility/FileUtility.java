package com.fileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	public String getDataFromProperties(String Key) throws IOException {
		FileInputStream fis= new FileInputStream("src/test/resources/New/config.properties");
		Properties pobj= new Properties();
		pobj.load(fis);
		String data= pobj.getProperty(Key);
		return data;
		
	}
}
