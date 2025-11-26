package com.utils;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel_Utils {
	static FileInputStream fis;
	static XSSFWorkbook wb;
	static XSSFSheet sh;
	static XSSFRow rw;
	static XSSFCell cl;

	public static int getrowcount(String xlfile, String sheet) throws IOException {
		fis = new FileInputStream(xlfile);
		wb = new XSSFWorkbook(fis);
		sh = wb.getSheet(sheet);
		int rowcount = sh.getLastRowNum();
		wb.close();
		fis.close();
		return rowcount;
	}

	public static int getcellcount(String xlfile, String sheet, int row) throws IOException {
		fis = new FileInputStream(xlfile);
		wb = new XSSFWorkbook(fis);
		sh = wb.getSheet(sheet);
		rw = sh.getRow(row);
		int cellcount = rw.getLastCellNum();
		wb.close();
		fis.close();
		return cellcount;
	}

	public static String getcelldata(String xlfile, String sheet, int row, int cell) throws IOException {
		fis = new FileInputStream(xlfile);
		wb = new XSSFWorkbook(fis);
		sh = wb.getSheet(sheet);
		rw = sh.getRow(row);
		cl = rw.getCell(cell);
		String Data;
		try {
			DataFormatter formatter = new DataFormatter();
			Data = formatter.formatCellValue(cl);
		} catch (Exception e) {
			Data = "";
		}
		wb.close();
		fis.close();
		return Data;

	}

}
