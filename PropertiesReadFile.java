package sales;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesReadFile {

	public static void main(String[] args) {
		try {
			FileInputStream nm= new FileInputStream("src\\sales\\pro.properties");
			Properties pr = new Properties();
			  pr.load(nm);
			  String df = pr.getProperty("sid");
			System.out.println(df);
			String dff = pr.getProperty("name");
			System.out.println(dff);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
