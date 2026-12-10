import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataInExcel {

	public void setDataIntoExcel(String SheetName,int rowNum,int celNum, String data) throws Throwable {

		FileInputStream fis= new FileInputStream("/src/test/resources/TestData/TestScriptData.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		 wb.getSheet(SheetName).getRow(rowNum).createCell(celNum);
		 FileOutputStream fos= new FileOutputStream("/src/test/resources/TestData/TestScriptData.xlsx");
		 wb.write(fos);
		 wb.close();
	}
}
