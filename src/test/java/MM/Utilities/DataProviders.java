package MM.Utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name="RegisterData")
	public String[][] RegData() throws IOException 
	{
		String path = ".\\TestData\\DataFramePractice.xlsx";
		ExcelUtility exu = new ExcelUtility(path);
		
		int rows = exu.getRowCount("Random");
		int cols = exu.getCellCount("Random", 1);
		
		String registerdata[][] = new String[rows][cols];
		
		for (int i=1; i<=rows;i++)
		{
			for (int j=0;j<cols;j++)
			{
				registerdata[i-1][j] = exu.getCellData("Random", i, j);
			}	
		}
		return registerdata;
	}

}
