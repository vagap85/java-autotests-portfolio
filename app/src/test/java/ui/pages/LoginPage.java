package ui.pages;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginPage {

    public LoginPage openPage() {
        open("https://www.saucedemo.com");
        return this;
    }

    // Меняем возвращаемый тип на InventoryPage
    public InventoryPage loginAs(String username, String password) {
        $("#user-name").setValue(username);
        $("#password").setValue(password);
        $("#login-button").click();
        
        // Возвращаем новый объект страницы, на которую перешли
        return new InventoryPage();
    }
}