package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {

    /**
     * Fetch all data from an Excel sheet as Object[][]
     */
    public static Object[][] getData(String excelPath, String sheetName) {
        try (FileInputStream fis = new FileInputStream(excelPath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);

            int rows = sheet.getPhysicalNumberOfRows();
            int cols = sheet.getRow(0).getLastCellNum();

            Object[][] data = new Object[rows - 1][cols];

            for (int i = 1; i < rows; i++) {
                Row row = sheet.getRow(i);
                for (int j = 0; j < cols; j++) {
                    Cell cell = row.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                    data[i - 1][j] = cell.toString();
                }
            }

            return data;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Fetch only company names from the first column of LoginData.xlsx
     */
    public static String[] getCompany() {
        String excelPath = "src/test/resources/testdata/LoginData.xlsx"; // Excel file path
        String sheetName = "Sheet1"; // change if needed
        int companyColumnIndex = 0;  // first column

        List<String> companies = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(excelPath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            int rows = sheet.getPhysicalNumberOfRows();

            for (int i = 1; i < rows; i++) {  // skip header row
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Cell cell = row.getCell(companyColumnIndex, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
                if (cell != null && !cell.toString().trim().isEmpty()) {
                    companies.add(cell.toString().trim());
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return companies.toArray(new String[0]);
    }
}
