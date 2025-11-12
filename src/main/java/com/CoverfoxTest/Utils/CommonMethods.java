package com.CoverfoxTest.Utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import java.util.logging.FileHandler;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class CommonMethods {
	private static final String String = null;

	public static void getScreenShot(WebDriver driver,String ScreenShotname) throws IOException
	{
		
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String timeStamp=new SimpleDateFormat("dd-MM-yyyy-HH-mm-ss").format(new Date());
		String path=System.getProperty("user.dir");
		File dest=new File(path + "/May_31_Selenium/screenshot"+ ScreenShotname+"_"+timeStamp+".png");
		System.out.println(dest);
		org.openqa.selenium.io.FileHandler.copy(src, dest);
	}
	public static String readDataFromExcel(String sheetName,int row,int cell) throws EncryptedDocumentException, IOException
	{
		FileInputStream myFile=new FileInputStream("C:\\Users\\Alisha\\eclipse-workspace\\CoverfoxTest\\src\\main\\resources\\testData\\Book1.xlsx");
		Sheet mySheet= WorkbookFactory.create(myFile).getSheet(sheetName);
		String testData = mySheet.getRow(row).getCell(cell).getStringCellValue();
		System.out.println(testData);
		return testData;}
	
	public static String readDataFromProperties(String key) throws IOException
	{
	Properties	property=new Properties();
		FileInputStream myFile=new FileInputStream("C:\\Users\\Alisha\\eclipse-workspace\\CoverfoxTest\\src\\main\\resources\\config\\config.properties");
		property.load(myFile);
	String value = property.getProperty(key);
		System.out.println("reading"+key+"value is"+value);
		return value;}
	
	public static void handlingdropdown(WebElement element,String visibletext)
	{
		Select select=new Select(element);
		select.selectByVisibleText(visibletext);
	}
		
		
	}
	
		
		
		
		
				
		

	

	

	
		
	

	
		
		
	


