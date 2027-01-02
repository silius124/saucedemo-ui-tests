package io.github.silius124.swaglabs.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class LoginPage {
    private final SelenideElement username = $("#user-name");
    private final SelenideElement password = $("#password");
    private final SelenideElement loginButton = $("#login-button");
    private final SelenideElement error = $("[data-test='error']");

    public LoginPage open(){
        Selenide.open("/");
        return this;
    }

    public InventoryPage loginAs(String user, String pass) {
        submit(user, pass);
        return new InventoryPage();
    }

    public LoginPage loginExpectingError(String user, String pass){
        submit(user, pass);
        return this;
    }

    public SelenideElement errorMessage(){
        return error;
    }

    private void submit(String user, String pass){
        username.setValue(user);
        password.setValue(pass);
        loginButton.click();
    }
}
