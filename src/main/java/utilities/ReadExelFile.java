package utilities;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class ReadExelFile {

    public static FileInputStream inputStream;
    public static XSSFWorkbook workbook;
    public static XSSFSheet excelSheet;
    public static XSSFRow row;
    public static XSSFCell cell;


    public static String getCellValue(String fileName, String sheetName, int rowNo, int collNo) {

        try {
            inputStream = new FileInputStream(fileName);
            workbook = new XSSFWorkbook(inputStream);
            excelSheet = workbook.getSheet(sheetName);
            cell = workbook.getSheet(sheetName).getRow(rowNo).getCell(collNo);

            workbook.close();

            return cell.getStringCellValue();
        } catch (Exception e) {
        }
        return "";

    }

    public static int getRowCount(String fileName, String sheetName) {
        try {
            inputStream = new FileInputStream(fileName);
            workbook = new XSSFWorkbook(inputStream);
            excelSheet = workbook.getSheet(sheetName);

            int row = excelSheet.getLastRowNum() + 1;

            workbook.close();

            return row;
        } catch (Exception e) {
        }
        return 0;

    }

    public static int getColCount(String fileName, String sheetName) {
        try {
            inputStream = new FileInputStream(fileName);
            workbook = new XSSFWorkbook(inputStream);
            excelSheet = workbook.getSheet(sheetName);

            int col = excelSheet.getRow(0).getLastCellNum();

            workbook.close();

            return col;
        } catch (Exception e) {
        }
        return 0;

    }

    public String getStringData(int sheetIndex, int row, int column) {
        return workbook.getSheetAt(sheetIndex).getRow(row).getCell(column).getStringCellValue();
    }

    public String getStringData(String sheetName, int row, int column) {
        return workbook.getSheet(sheetName).getRow(row).getCell(column).getStringCellValue();
    }

    public double getNumericData(String sheetName, int row, int column) {
        return workbook.getSheet(sheetName).getRow(row).getCell(column).getNumericCellValue();
    }


}

