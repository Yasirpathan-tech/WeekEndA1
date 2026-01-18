package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

import com.crm.FileUtilitiy.ReadFromExcel;

public class MultipleDataFromExcel {

	public class ReadExcel2 {
		public class ReadExcel {
			@Test(enabled=false)
			public void main() throws IOException {
			
				String username1 = ReadFromExcel.single("Sheet1", 0, 0);
				String password1 = ReadFromExcel.single("Sheet1", 0, 1);
				String username2 = ReadFromExcel.single("Sheet1", 1, 0);
				String password2 = ReadFromExcel.single("Sheet1", 1, 1);
				String username3 = ReadFromExcel.single("Sheet1", 2, 0);
				String password3 = ReadFromExcel.single("Sheet1", 2, 1);
				System.out.println(username1);
				System.out.println(password1);
				System.out.println(username2);
				System.out.println(password2);
				System.out.println(username3);
				System.out.println(password3);
				
				
			}
	@Test(enabled=false)
	public void main2() throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\Expert\\Desktop\\SeleniumResource\\DemoWebShop1.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		int row = sh.getPhysicalNumberOfRows();
		int colom = sh.getRow(0).getPhysicalNumberOfCells();
		String[][]str= new String[row][colom];
		System.out.println(row+"=="+colom);
		for(int i=0;i<row;i++) {
			for(int j=0;j<colom;j++) {
				str[i][j] = sh.getRow(i).getCell(j).toString();
				
			}
			
		}
		System.out.print(str[0][0]);
		System.out.print(str[0][1]);
		System.out.print(str[1][0]);
		System.out.print(str[1][1]);
		System.out.print(str[2][0]);
		System.out.print(str[2][1]);
	}
	 	}
		
@Test
public void main3() throws EncryptedDocumentException, IOException {
	String[][]base = ReadFromExcel.multiple("Sheet1");
	System.out.println(base[0][0]);
}
	}

}
