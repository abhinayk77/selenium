package Day13;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.sql.SQLOutput;

public class readexcelfile  {
    public static void main(String[] args) throws Exception{
        FileInputStream file = new FileInputStream(System.getProperty("user.dir")+ "\\exceldata\\Stad1.xlsx");
        XSSFWorkbook workbook=new XSSFWorkbook(file);
        XSSFSheet sheet=workbook.getSheet("Sheet1");
        int totalRows  =sheet.getLastRowNum();//Return Total no of rows that contains data in it
        int totalColumns = sheet.getRow(1).getLastCellNum();
        System.out.println("Row count is :"+totalRows);
        System.out.println("Colums count is:"+totalColumns);
        for(int r=0;r<=totalRows;r++)
        {
            XSSFRow currentRow = sheet.getRow(r);
            for(int c=0;c<totalColumns;c++)
            {
                XSSFCell cell = currentRow.getCell(c);
                System.out.println(cell.toString()+"\t");
            }
            System.out.println();
        }
       // workbook.close();
        file.close();
    }
}
