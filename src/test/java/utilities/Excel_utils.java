package utilities;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel_utils {
	public static int getRowCount(String xy,String Sheet) {
		try {
		FileInputStream fi=new FileInputStream(xy);//to open a file path
		XSSFWorkbook wb=new XSSFWorkbook(fi);//to open sheet
		return wb.getSheet(Sheet).getLastRowNum();//to count the number of rows and return back the value
		
	}
		catch(Exception e) {
			return 0;//return to a default value when error occurs
		}

}
	public static String getCellValString(String xy,String Sheet,int r,int c){
		//r and c are respective row and column
	try {
		FileInputStream fi=new FileInputStream(xy);//to open a file path
	    XSSFWorkbook wb=new XSSFWorkbook(fi);//to open sheet
	    XSSFCell cell=wb.getSheet(Sheet).getRow(r).getCell(c);//locate the cell
	    
	    if(cell.getCellType()==CellType.STRING) {
	    	return cell.getStringCellValue();
	    }
	    else {
	    	return cell.getRawValue();
	    }
	}
	
catch(Exception e) {
	return "";
}
	
	}
	


}
