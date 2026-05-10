package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders 
{
	@DataProvider(name= "LoginData")
	public String [][] getData() throws IOException
	{
		String path =".\\testData\\Opencart_Login_Data.xlsx"; //Taking Excel file from testdata
		
		ExcelUtility xlutil= new ExcelUtility(path); // object for ExcelUtility
		
		int totalrows = xlutil.getRowCount("Sheet1");
		int totalcols = xlutil.getCellCount("Sheet1", 1);
		
		String logindata[][]= new String[totalrows][totalcols]; //created 2d array
		
		//Read the data from Excel storing into the 2D array
		
		for(int i= 1;i<=totalrows;i++)
		{
			for (int j=0;j<totalcols;j++)
			{
				logindata[i-1][j]= xlutil.getCellData("Sheet1", i, j);
			}
		}
		
		return logindata; //returning 2D array
		
	}
}
