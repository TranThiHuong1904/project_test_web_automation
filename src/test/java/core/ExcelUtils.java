package core;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ss.usermodel.Row;

public class ExcelUtils {
    public static String path = "src/test/resources/data/Excel_test.xlsx";
    static Workbook workbook;
    static Sheet sheet;
    public static Object[][] getTestDataByTestCase(String sheetName, String testCaseName) {
        List<Object[]> dataList = new ArrayList<>();

        try (FileInputStream file = new FileInputStream(path)) {
            Workbook workbook = WorkbookFactory.create(file);
            Sheet sheet = workbook.getSheet(sheetName);

            int rowCount = sheet.getLastRowNum();
            int colCount = sheet.getRow(0).getLastCellNum();

            for (int i = 1; i <= rowCount; i++) {
                Row row = sheet.getRow(i);

                String tcName = row.getCell(0).toString(); // cột testcase

                if (tcName.equalsIgnoreCase(testCaseName)) {
                    Object[] rowData = new Object[colCount - 1];

                    for (int j = 1; j < colCount; j++) {
                        rowData[j - 1] = row.getCell(j).toString();
                    }
                    dataList.add(rowData);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return dataList.toArray(new Object[0][0]);
    }


}
