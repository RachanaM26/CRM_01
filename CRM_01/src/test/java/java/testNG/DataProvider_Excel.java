	package testNG;

	import org.testng.annotations.DataProvider;
	import org.testng.annotations.Test;

import com.fileUtility.ExcelUtility;
import com.fileUtility.FileUtility;


	public class DataProvider_Excel {
		@DataProvider
		public Object[][] org() throws Exception {
			ExcelUtility eu = new ExcelUtility();
			Object obj[][] = new Object[eu.getRowCount("org")-1][eu.getColumnCount("org")];
			
			for(int i =0;i<eu.totalNumberOfRows("org")-1;i++) {
				for(int j=0;j<eu.totalNumberOfColumns("org");j++) {
						obj[i][j]=eu.readDataFromExcel("org", i+1, j);
				}
			}
			return obj;
		}
		
		@DataProvider
		public Object[][] orgIndTyp() throws Exception{
			ExcelUtility eu = new ExcelUtility();
			Object obj[][] = new Object[eu.totalNumberOfRows("Org_WithIndustryType")-1][eu.totalNumberOfColumns("Org_WithIndustryType")];
			
			for(int i =0;i<eu.totalNumberOfRows("Org_WithIndustryType")-1;i++) {
				for(int j=0;j<eu.totalNumberOfColumns("Org_WithIndustryType");j++) {
						obj[i][j]=eu.readDataFromExcel("Org_WithIndustryType", i+1, j);
				}
			}
			return obj;
		}
		
		@Test(dataProvider = "org")
		public void printing1(String data) {
			System.out.println("Data:"+data);
		}
		
		@Test(dataProvider = "orgIndTyp")
		public void printing2(String org,String ind,String typ) {
			System.out.println("Org:"+org+" Ind:"+ind+" Typ:"+typ);
		}
	}

