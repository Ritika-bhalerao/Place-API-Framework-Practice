package utils;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import static org.apache.poi.ss.util.CellUtil.getRow;

public class ExcelReader {
public static Map<String ,String> getData(String filePath, String sheetName){
    Map<String,String> data = new HashMap<>();

    try{
        InputStream openfile = ExcelReader.class
                .getClassLoader()
                .getResourceAsStream(filePath);

        if (openfile == null) {
            throw new RuntimeException("File not found: " + filePath);
        }

        XSSFWorkbook workbook = new XSSFWorkbook(openfile);
        XSSFSheet sheet = workbook.getSheet(sheetName);

        int row =1; // Use Excel row number 1 (second row)
        /*
        col = 0

        ↓
    +------------+--------------+-------------+
            0  | username   | password     | role        |
    +------------+--------------+-------------+
            1  | admin      | admin123     | QA          |
    +------------+--------------+-------------+

         */

        for(int col = 0 ; col < sheet.getRow(0).getLastCellNum();col++){
          String key = sheet.getRow(0).getCell(col).getStringCellValue();
          String value = sheet.getRow(row).getCell(col).toString();
            data.put(key, value);
        }

        workbook.close();

    } catch (Exception e) {
        throw new RuntimeException(e);
    }
    return data;
}
}
