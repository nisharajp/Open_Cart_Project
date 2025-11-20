package utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import testBase.BaseClass;
import java.io.FileInputStream;
import java.io.IOException;


public class ExcelUtilityClass extends BaseClass {

    public static void main(String[] args)throws IOException {

        FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\testData\\testdata.xlsx");
        XSSFWorkbook wb = new XSSFWorkbook(file);
        Sheet sheet = wb.getSheet("LoginData");

        int rows = sheet.getLastRowNum();
        int cells = sheet.getRow(1).getLastCellNum();

        System.out.println("Row Number :"+ rows);
        System.out.println("Cell Number :"+ cells);

        for(int r = 0; r < rows; r++){
          Row currentRow= sheet.getRow(r);
            for(int c =0; c < cells;c++){
              Cell cell= currentRow.getCell(c);

                System.out.println(currentRow);
                System.out.print(cell.toString()+"\t");
                System.out.print(" ");

            }
        }

    }
}
