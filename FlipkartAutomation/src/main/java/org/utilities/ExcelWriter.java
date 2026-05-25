package org.utilities;

import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWriter {
	
	public static void  writeData(String name,String price, String storage, String battery) { 
		try {
			XSSFWorkbook workBook = new XSSFWorkbook();
			XSSFSheet sheet = workBook.createSheet("Mobiles");
			
			Row header = sheet.createRow(0);
			
			header.createCell(0).setCellValue("Mobile Name");
			header.createCell(1).setCellValue("price");
			header.createCell(2).setCellValue("storage");
			header.createCell(3).setCellValue("battery");
			
			Row row = sheet.createRow(1);
			
			row.createCell(0).setCellValue(name);
			row.createCell(1).setCellValue(price);
			row.createCell(2).setCellValue(storage);
			row.createCell(3).setCellValue(battery);
			
			FileOutputStream fos = new FileOutputStream("output/MobileDetails.xlsx");
			
			workBook.write(fos);
			
			workBook.close();
			
			System.out.println("Excel Written Successfully");

		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
