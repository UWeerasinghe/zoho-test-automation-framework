package utils;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.IOException;
import java.io.InputStream;
import org.apache.poi.ss.usermodel.DataFormatter;

public class ExcelFileReader {

    public Object[][] getData(String excelFileName, String excelSheetName) throws IOException {
        //File file = new File();
        ClassLoader classLoader = getClass().getClassLoader();
        InputStream inputStream = classLoader.getResourceAsStream(excelFileName+".xlsx");

        Workbook workBook = WorkbookFactory.create(inputStream);
        Sheet sheet = workBook.getSheet(excelSheetName);

        int rowCount = sheet.getLastRowNum();
        //System.out.println(rowCount);
        Row row = sheet.getRow(0);
        int colCount = row.getLastCellNum();
        //System.out.println(colCount);

        DataFormatter formatter = new DataFormatter();
        String testData[][] = new String[rowCount][colCount];

        for(int i=1;i<=rowCount;i++){
            for(int j=0;j<colCount;j++){
                testData[i-1][j] = formatter.formatCellValue(sheet.getRow(i).getCell(j));
                //System.out.println(testData[i-1][j]);
            }
        }
        return testData;
    }
}
