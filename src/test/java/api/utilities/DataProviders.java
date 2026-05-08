package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

    // Path of Excel file
    String path = System.getProperty("user.dir") + "/testdata/userdata.xlsx";

    // ==============================
    // DataProvider 1:
    // Get all data from Excel sheet
    // Store in 2D Object Array
    // ==============================
    @DataProvider(name = "Data")
    public String[][] getAllData() throws IOException {

        XLUtility xl = new XLUtility(path);

        int rowNum = xl.getRowCount("Sheet1");
        int colCount = xl.getCellCount("Sheet1", 1);

        String apidata[][] = new String[rowNum][colCount];

        for (int i = 1; i <= rowNum; i++) { // row starts from 1 (skip header)
            for (int j = 0; j < colCount; j++) {

                apidata[i - 1][j] = xl.getCellData("Sheet1", i, j);
            }
        }

        return apidata;
    }

    // ==========================================
    // DataProvider 2:
    // Get only username column from Excel sheet
    // Store in 1D Object Array
    // ==========================================
    @DataProvider(name = "UserNames")
    public String[] getUserNames() throws IOException {

        XLUtility xl = new XLUtility(path);

        int rowNum = xl.getRowCount("Sheet1");

        String usernames[] = new String[rowNum];

        for (int i = 1; i <= rowNum; i++) {

            // Assuming username is in column 1
            // Change index if needed
            usernames[i - 1] = xl.getCellData("Sheet1", i, 1);
        }

        return usernames;
    }
}