package com.spotify.generic;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * It is a generic class which contains methods for reading data from
 * external files such as property and excel files
 */
public class FileUtility {
public String getPropertyData(String keyName) throws IOException {
FileInputStream fis=new FileInputStream("./src/test/resources/commondata.properties");
Properties p=new Properties();
p.load(fis);
String value = p.getProperty(keyName);
return value;
}
public String getExcelData(String sheetName, int rowIndex, int cellIndex) throws EncryptedDocumentException, IOException {
FileInputStream fis=new FileInputStream("./src/test/resources/testscript.xlsx");
Workbook wb=WorkbookFactory.create(fis);
return wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex).getStringCellValue();
}
public void setExcelData(String sheetName, int rowIndex, int cellIndex, String value) throws EncryptedDocumentException, IOException {
FileInputStream fis=new FileInputStream("./src/test/resources/testscript.xlsx");
Workbook wb=WorkbookFactory.create(fis);
wb.getSheet(sheetName).getRow(rowIndex).createCell(cellIndex).setCellValue(value);
FileOutputStream fos=new FileOutputStream("./src/test/resources/testscript.xlsx");
wb.write(fos);
wb.close();
}
}
