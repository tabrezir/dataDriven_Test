package dataReader;

import config.BaseClass;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;
import pageObjects.UnsecuredPage;

import java.io.FileInputStream;

import java.io.IOException;

public class ExcelReader {
@Test
    public void excelConnectionRead(Integer int1) throws IOException {
        FileInputStream xlsfile = new FileInputStream("D:\\QA\\IntelliJ\\unsecured_app\\src\\test\\resources\\extracted_data.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(xlsfile); //open workbook
        XSSFSheet sheet = workbook.getSheet("Sheet1"); //open sheet
        int rowNumber = sheet.getPhysicalNumberOfRows();
        int columnCount = sheet.getRow(0).getPhysicalNumberOfCells();
        String row1cell0 = sheet.getRow(1).getCell(0).getStringCellValue();
        System.out.println(rowNumber);
        System.out.println(columnCount);
    System.out.println(row1cell0);

    UnsecuredPage upg = new UnsecuredPage(BaseClass.getDriver());

    upg.enterFirstName(sheet.getRow(int1).getCell(0).getStringCellValue());
    upg.enterLastName(sheet.getRow(int1).getCell(1).getStringCellValue());
    upg.enterSSN(sheet.getRow(int1).getCell(2).getStringCellValue());
    upg.enterDOB(sheet.getRow(int1).getCell(3).getStringCellValue());
    upg.selectCitizenshipStatus(sheet.getRow(int1).getCell(4).getStringCellValue());
    upg.enterHomePhone(sheet.getRow(int1).getCell(5).getStringCellValue());
    upg.enterMobilePhone(sheet.getRow(int1).getCell(6).getStringCellValue());
    upg.enterEmail(sheet.getRow(int1).getCell(7).getStringCellValue());

    upg.clickSubmit();






//    for(int r=1; r<rowNumber;r++){
//
//            upg.enterFirstName(sheet.getRow(r).getCell(0).getStringCellValue());
//            upg.enterLastName(sheet.getRow(r).getCell(1).getStringCellValue());
//            upg.enterSSN(sheet.getRow(r).getCell(2).getStringCellValue());
//            upg.enterDOB(sheet.getRow(r).getCell(3).getStringCellValue());
//            upg.selectCitizenshipStatus(sheet.getRow(r).getCell(4).getStringCellValue());
//            upg.enterHomePhone(sheet.getRow(r).getCell(5).getStringCellValue());
//            upg.enterMobilePhone(sheet.getRow(r).getCell(6).getStringCellValue());
//            upg.enterEmail(sheet.getRow(r).getCell(7).getStringCellValue());
//
//        upg.clickSubmit();
//
//    }



    }




}