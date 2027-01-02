package io.github.silius124.swaglabs;

import com.codeborne.selenide.Configuration;
import io.github.silius124.swaglabs.pages.InventoryPage;
import io.github.silius124.swaglabs.pages.LoginPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class LoginTest {
    @BeforeAll
    static void setUpAll() {
        Configuration.baseUrl = "https://www.saucedemo.com";
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    void validUserCanLogIn() {
        InventoryPage inventoryPage = new LoginPage().open().loginAs("standard_user","secret_sauce");
        webdriver().shouldHave(urlContaining("inventory"));
        inventoryPage.getInventoryItem().shouldBe(visible);
    }

    @ParameterizedTest(name = "{0} / {1} - {2}")
    @CsvSource({
            "standard_user, wrong, 'Epic sadface: Username and password do not match any user in this service'",
            "locked_out_user, secret_sauce,'Epic sadface: Sorry, this user has been locked out.'",
            "wrong, secret_sauce, 'Epic sadface: Username and password do not match any user in this service'",
            "'','','Epic sadface: Username is required'",
            "standard_user,'','Epic sadface: Password is required'"
    })
    void invalidCredentialShowError(String username, String password, String textError) {
        new LoginPage().open().loginExpectingError(username, password).errorMessage().shouldHave(exactText(textError));

    }



}
