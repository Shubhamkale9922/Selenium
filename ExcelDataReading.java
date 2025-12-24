package sales;

import java.io.File;  //some error at excel data  use character in password it cannot read String and Integer At same Time 
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataReading {
    public static void main(String[] args) {
        try {
            File file = new File("C:\\Users\\shubh\\eclipse-workspace\\Testing_selenium\\src\\sales\\TestEx.xlsx");
            FileInputStream fis = new FileInputStream(file);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheet("abc");  // also we can access data by getstring method

            DataFormatter formatter = new DataFormatter();  // this is an second method to get a data by excel using data formater 

            for (int r = 0; r <= sheet.getLastRowNum(); r++) {
                if (sheet.getRow(r) == null) continue;

                for (int c = 0; c < sheet.getRow(r).getLastCellNum(); c++) {
                    if (sheet.getRow(r).getCell(c) == null) {
                        System.out.print("NULL\t");
                        continue;
                    }

                    String value = formatter.formatCellValue(sheet.getRow(r).getCell(c));
                    System.out.print(value + "\t");
                }
                System.out.println();
            }

            workbook.close();
            fis.close();

        } catch (IOException e) {
            System.out.println("Some Error Occurred During Execution ");
            e.printStackTrace();
        }
    }
}
