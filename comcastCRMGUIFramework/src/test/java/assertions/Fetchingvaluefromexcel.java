package assertions;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Fetchingvaluefromexcel {

	public static void main(String[] args) throws Throwable {

		FileInputStream fis=new FileInputStream("./testdata/testScriptdata.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("DW");
		int lastRowNum = sh.getLastRowNum();
		for (int i = 0; i <lastRowNum; i++) {
			int lastCellNum = sh.getRow(i).getLastCellNum();
			for (int j = 0; j <lastCellNum; j++) {
				System.out.print(sh.getRow(i).getCell(j).toString()+"\t");
			}
			System.out.println();
			
		}
		
	}

}
