package tests;

import core.BaseTest_Chrome;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.Step;
import core.ExcelUtils;

import java.io.IOException;

public class Run_TestScript extends BaseTest_Chrome {
    Step step;

    @DataProvider
    public Object[][] loginTC01Data() {
        return ExcelUtils.getTestDataByTestCase("LoginData", "TC_01");
    }

    @DataProvider
    public Object[][] loginTC02Data() {
        return ExcelUtils.getTestDataByTestCase("LoginData", "TC_02");
    }

    @DataProvider
    public Object[][] loginTC05Data() {
        return ExcelUtils.getTestDataByTestCase("LoginData", "TC_05");
    }

    /**
     * Test Case ID: TC_01
     * Tên test case: Đăng nhập thành công và hiển thị tên user
     *
     * Mục đích:
     *   - Kiểm tra chức năng đăng nhập với tài khoản hợp lệ.
     *
     * Bước thực hiện:
     *   1. Truy cập trang https://www.phptravels.net/login
     *   2. Nhập username: user@phptravels.com
     *   3. Nhập password: demouser
     *   4. Nhấn nút "Sign In"
     *   5. Kiểm tra thông báo "Hi, Demo Welcome Back" xuất hiện trên màn hình.
     *
     * Dữ liệu kiểm thử:
     *   - Username: user@phptravels.com
     *   - Password: demouser
     *
     * Kết quả mong đợi:
     *   - Hiển thị thông báo "Hi, Demo Welcome Back" sau khi đăng nhập thành công.
     */
    @Test(dataProvider = "loginTC01Data")
    public void testCase1(String username, String password) throws Exception {
        step = new Step(driver);
        step.gotToUrl();
        step.login(username, password);
        step.clickElement(step.signIn_Button);
        step.verifyText(step.dashboardItem("Wallet Balance"), "Wallet Balance");
        step.verifyText(step.dashboardItem("Total Bookings"), "Total Bookings");
        step.verifyText(step.dashboardItem("Pending Invoices"), "Pending Invoices");

    }

    /**
     * Test Case ID: TC_02
     * Tên test case: Kiểm tra chức năng nút Remember Me
     *
     * Mục đích:
     *   - Đảm bảo button "Remember Me" có thể chọn được.
     *
     * Bước thực hiện:
     *   1. Truy cập trang https://www.phptravels.net/login
     *   2. Click vào checkbox "Remember Me"
     *   3. Kiểm tra checkbox đã được chọn
     *
     * Dữ liệu kiểm thử: Không cần nhập liệu.
     *
     * Kết quả mong đợi:
     *   - Checkbox "Remember Me" được chọn sau khi click
     */
    @Test(dataProvider = "loginTC02Data")
    public void testCase2(String username, String password) throws Exception {
        step = new Step(driver);
        step.gotToUrl();
        step.login(username, password);
        step.clickElement(step.radio_buttton_remember);
        step.isenable(step.radio_buttton_remember);
    }

    /**
     * Test Case ID: TC_03
     * Tên test case: Kiểm tra thông tin placeholder
     *
     * Mục đích:
     *   - Đảm bảo trường email và password có placeholder đúng.
     *
     * Bước thực hiện:
     *   1. Truy cập trang https://www.phptravels.net/login
     *   2. Kiểm tra placeholder của trường email là "Email"
     *   3. Kiểm tra placeholder của trường password là "Password"
     *
     * Dữ liệu kiểm thử: Không cần nhập liệu.
     *
     * Kết quả mong đợi:
     *   - Placeholder trường email là "Email"
     *   - Placeholder trường password là "Password"
     */
    @Test(priority = 3)
    public void testCase3() throws Exception {
        step = new Step(driver);
        step.gotToUrl();
        // Kiểm tra placeholder của email
        step.verifyPlaceholder("email", "name@example.com");
        // Kiểm tra placeholder của password
        step.verifyPlaceholder("password", "Enter your password");
    }

    /**
     * Test Case ID: TC_04
     * Tên test case: Logout successful
     *
     * Mục đích:
     *   - Kiểm tra chức năng login thành công.
     *
     * Bước thực hiện:
     *   1. Click avatar (Demo User)
     *   2. Click Logout
     *
     * Dữ liệu kiểm thử: Không cần nhập liệu.
     *
     * Kết quả mong đợi:
     *   - Redirect về trang Home / Login
     *   - Avatar user biến mất
     *   - Hiện nút Login
     */
    @Test(priority = 4)
    public void testCase4() throws Exception {
        step = new Step(driver);
        step.gotToUrl();
        step.loginSuccess();
        step.LogoutUser("Demo User");
        step.verifyUserCanLogoutSuccessfully();
    }

    /**
     * Test Case ID: TC_05
     * Tên test case: Login fail
     *
     * Mục đích:
     *   - Kiểm tra chức năng login không công.
     *   1. Truy cập trang https://www.phptravels.net/login
     *   2. Nhập username: user@phptravels.com
     *   3. Nhập password: 111
     *   4. Nhấn nút "Sign In"
     *   5. Kiểm tra thông báo "Invalid Login" xuất hiện trên màn hình.
     *
     * Dữ liệu kiểm thử:
     *   - Username: user@phptravels.com
     *   - Password: 111
     *
     * Kết quả mong đợi:
     *   - Hiển thị thông báo "Invalid Login" sau khi nhập sai password.
     */
    @Test(dataProvider = "loginTC05Data")
    public void testCase5(String username, String password) throws Exception {
        step = new Step(driver);
        step.gotToUrl();
        step.login(username, password);
        step.clickElement(step.signIn_Button);
        step.verifyInvalidLoginPopup();
    }
}
