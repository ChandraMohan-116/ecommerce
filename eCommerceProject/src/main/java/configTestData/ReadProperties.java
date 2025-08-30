package configTestData;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ReadProperties extends Thread {
	
	static File file = new File("AppTestData\\LoginPage.properties");
	public static Properties prop;
	
	public ReadProperties()  {
		
		
		
		try {
				
			FileInputStream fis = new FileInputStream(file);
			prop = new Properties();
			prop.load(fis);
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}catch(FileNotFoundException s) {
			s.printStackTrace();
		}catch(IOException ex) {
			ex.printStackTrace();
	}finally {
		
		if(file.exists()) {
			System.out.println("Files loaded successfully");
		}else {
			System.out.println("Does not loaded");
		}
		
	}
		
	}
	
	public String getSqlReadQuery() {
		return prop.getProperty("sqlreadquery");
	}
	
	public  String getSqlPath() {
		return prop.getProperty("sqlpath");
	}
	
	public String getSqlUserName() {
		return prop.getProperty("sqlusername");
	}
	
	public String getSqlPassowrd() {
		return prop.getProperty("sqlpassword");
	}
	
	public String getSqlDriver() {
		return prop.getProperty("sqldriver");
	}
	
	
	
	public static String getJsonPath() {
		return prop.getProperty("jsonPath");
	}
	
	
	public String getExcelFilePath() {
		return prop.getProperty("excelFilePath");
	}
	
	public String getExcelSheetName() {
		return prop.getProperty("excelSheetName");
	}
	
	
	public String getSalary() {
		return prop.getProperty("salary");
	}
	
	public String getYears() {
		return prop.getProperty("years");
	}
	
	
	public String getBrowserType() {
		return prop.getProperty("browserType");
	}
	
	public String getAppUrl() {
		return prop.getProperty("appUrl");
	}
	
	
	public String getUserName() {
		return prop.getProperty("username");
	}
	

	public String getPassword() {
		return prop.getProperty("password");
	}
}
