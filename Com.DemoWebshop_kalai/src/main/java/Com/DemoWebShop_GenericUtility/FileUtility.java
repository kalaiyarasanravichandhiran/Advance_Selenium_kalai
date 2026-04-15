package Com.DemoWebShop_GenericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
	public String readDataFromPropertyFile(String key) throws IOException {

		FileInputStream fis = new FileInputStream(FrameWorkConstants.propertyFilepath);// used to locate the file where
																						// we store
		Properties pro = new Properties();// object creation for using property file
		pro.load(fis);// used to load the property files
		String value = pro.getProperty(key);// get the key value
		return value;
	}

	public String readDataFromExcelFile(String sheetName, int rowNum, int cellNum)
			throws EncryptedDocumentException, IOException {

		FileInputStream fis = new FileInputStream(FrameWorkConstants.excelFilepath);// locate the file path
		Workbook wb = WorkbookFactory.create(fis);// used to fetch the data from Excel
		String value = wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).getStringCellValue();
		return value;
	}

}
