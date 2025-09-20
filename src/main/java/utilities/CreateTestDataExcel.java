package utilities;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;

public class CreateTestDataExcel {
    public static void main(String[] args) {
        Workbook workbook = new XSSFWorkbook();

        // Sheet1: Kullanıcı Bilgileri
        Sheet sheet1 = workbook.createSheet("Sheet1");
        Object[][] userData = {
                {"Kullanıcı Adı", "Şifre", "Yetki Seviyesi"},
                {"admin", "admin123", "Yüksek"},
                {"test_user", "test@123", "Orta"},
                {"guest", "guest123", "Düşük"}
        };
        populateSheet(sheet1, userData);

        // Sheet2: Ürün Bilgileri
        Sheet sheet2 = workbook.createSheet("Sheet2");
        Object[][] productData = {
                {"Ürün Adı", "Fiyat", "Stok Durumu"},
                {"Telefon", 5000, "Var"},
                {"Laptop", 10000, "Yok"},
                {"Tablet", 3000, "Var"}
        };
        populateSheet(sheet2, productData);

        // Sheet3: Customer Bilgileri
        Sheet sheet3 = workbook.createSheet("Kullanıcı Info");
        Object[][] customerData = {
                {"Kullanıcı Adı", "Şifre"},
                {"ahmetfurkan.user@querycart.com", "Query.151224"},
                {"anil.userr@querycart.com", "Query.151224"},
                {"bahadirkara.user@querycart.com", "Query.151224"},
                {"bahadiroz.user@querycart.com", "Query.151224"},
                {"cerenkilic.user@querycart.com", "Query.151224"},
                {"elifdemirci.user@querycart.com", "Query.151224"},
                {"esranur.user@querycart.com", "Query.151224"},
                {"ipek.user@querycart.com", "Query.151224"},
                {"neslihan.user@querycart.com", "Query.151224"},
                {"sema.user@querycart.com", "Query.151224"},
                {"serat.user@querycart.com", "Query.151224"}
        };
        populateSheet(sheet3, customerData);

        // Sheet4: Admin Bilgileri
        Sheet sheet4 = workbook.createSheet("Admin Info");
        Object[][] adminData = {
                {"Kullanıcı Adı", "Şifre"},
                {"ahmetfurkan.manager@querycart.com", "Query.05042025"},
                {"anil.manager@querycart.com", "Query.05042025"},
                {"bahadirkara.manager@querycart.com", "Query.05042025"},
                {"bahadiroz.manager@querycart.com", "Query.05042025"},
                {"cerenkilic.manager@querycart.com", "Query.05042025"},
                {"elifdemirci.manager@querycart.com", "Query.05042025"},
                {"esranur.manager@querycart.com", "Query.05042025"},
                {"ipek.manager@querycart.com", "Query.05042025"},
                {"neslihan.manager@querycart.com", "Query.05042025"},
                {"sema.manager@querycart.com", "Query.05042025"},
                {"serat.manager@querycart.com", "Query.05042025"}
        };
        populateSheet(sheet4, adminData);

        // Sheet: US_017 Geçerli datalar
        Sheet US_017 = workbook.createSheet("Valid Address Data");
        Object[][] validAddressData = {
                {"Title", "1stPersonInformation", "2ndPersonInformation", "3rdPersonInformation"},
                {"Full Name", "Schweinsteiger", "Ronaldinho", "Materazzi"},
                {"Email", "Schweinsteiger@gmail.com", "R10@hotmail.com", "mate@gmail.com"},
                {"Phone", "5125466325", "588654129", "4392483289"},
                {"Address", "German", "Brazil", "Italy"},
                {"City", "Hamburg", "Roraima", "Sicily"},
                {"District", "Harburg", "Bonfim", "Mascali"},
                {"ZipCode", "6478", "66874", "1234"},
                {"Street Address", "Hamburg", "Samba", "Masc"}
        };
        populateSheet(US_017, validAddressData);

        // Sheet: us002 datalari
        Sheet us002 = workbook.createSheet("Us_002");
        Object[][] us002Data = {
                {"AranacakKelime", "dress"}

        };
        populateSheet(us002, us002Data);

        // Sheet: US_019 Geçerli datalar
        Sheet US_019 = workbook.createSheet("Address Data");
        Object[][] us_019_Data = {
                {"dataName", "value"},
                {"FullName", "Ceren Kilic"},
                {"Email", "cerenkilic.user@querycart.com"},
                {"EmptyFullName", ""},
                {"Phone", "5555555555"},
                {"EmptyPhoneNumber", ""},
                {"Address", "Turkey"},
                {"City", "Ankara Province"},
                {"District", "Ankara"},
                {"ZipCode", "06497"},
                {"Street Address", "Lale sok. AltinKanat Apt."},
                {"Empty Street Address", ""},
                {"EmailWithout@", "cerenkilic.userquerycart.com"},
                {"EmailWithoutTldDomain", "cerenkilic.user@querycart"},
                {"EmailWithoutSldDomain", "cerenkilic.user@.com"},
                {"EmailWithoutLocalPart", "@querycart.com"},
        };
        populateSheet(US_019, us_019_Data);

        // Sheet: us020 datalari
        Sheet US_020 = workbook.createSheet("US_020");
        Object[][] US_020Datalari = {
                {"ValidChangePasswordData", "InvalidPasswordData"},
                {"Query.151224", "123456"},
                {"", "Query151224"},
                {"", "Queryyy"},
                {"", "Q123."}

        };
        populateSheet(US_020, US_020Datalari);

// Sheet: US021 dataları
        Sheet us021 = workbook.createSheet("US_021");
        Object[][] us021Data = {
                {"dataName", "value"},
                {"phoneNumber", "55555"},
                {"validPhone", "55555"},
                {"phoneEmpty", ""},
                {"password", "Ceren321."},
                {"fullName", "Amelie Poulain"},
                {"fullNameEmpty", ""},
                {"validEmail", "amelie@gmail.com"},
                {"emailEmpty", ""},
                {"emailWithout@", "ameliegmail.com"},
                {"emailWithoutTldDomain", "amelie@gmail"},
                {"emailWithoutSldDomain", "amelie@.com"},
                {"emailWithoutLocalPart", "@gmail.com"},

        };
        populateSheet(us021, us021Data);

		// Sheet: us025 datalari
		Sheet us025 = workbook.createSheet("Us_025");
		Object[][] us025Data = {
				{"ReturnNote", "It did not meet my expectations. I would like to return it."}

		};
		populateSheet(us025, us025Data);

        // Excel dosyası olarak kaydet
        try (FileOutputStream fos = new FileOutputStream("src/test/resources/TestData.xlsx")) {
            workbook.write(fos);
            System.out.println("Excel dosyası başarıyla oluşturuldu: TestData.xlsx");
        } catch (IOException e) {
            System.err.println("Excel dosyası oluşturulurken hata meydana geldi: " + e.getMessage());
        }


        // Excel dosyasını kaydet
        try (FileOutputStream fos = new FileOutputStream("src/test/resources/TestData.xlsx")) {
            workbook.write(fos);
            System.out.println("Excel dosyası başarıyla oluşturuldu: TestData.xlsx");
        } catch (IOException e) {
            System.err.println("Excel dosyası oluşturulurken hata meydana geldi: " + e.getMessage());
        }


    }

    private static void populateSheet(Sheet sheet, Object[][] data) {
        int rowCount = 0;
        for (Object[] rowData : data) {
            Row row = sheet.createRow(rowCount++);
            int columnCount = 0;
            for (Object field : rowData) {
                Cell cell = row.createCell(columnCount++);
                if (field instanceof String) {
                    cell.setCellValue((String) field);
                } else if (field instanceof Integer) {
                    cell.setCellValue((Integer) field);
                }
            }
        }
    }
}
