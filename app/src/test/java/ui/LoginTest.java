package ui;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ui.pages.InventoryPage;
import ui.pages.LoginPage;

@Epic("UI Tests")
@Feature("Authentication & Cart")
class LoginTest {

    @Test
    @Story("Successful login")
    @DisplayName("Успешный логин стандартным пользователем")
    void successfulLogin() {
        InventoryPage inventoryPage = new LoginPage()
                .openPage()
                .loginAs("standard_user", "secret_sauce");

        inventoryPage.shouldBeOpened()
                     .shouldHaveItemsCount(6);
    }

    @Test
    @Story("Add item to cart")
    @DisplayName("Добавление товара в корзину обновляет счетчик")
    void addItemToCart() {
        InventoryPage inventoryPage = new LoginPage()
                .openPage()
                .loginAs("standard_user", "secret_sauce");

        inventoryPage.addFirstItemToCart()
                     .shouldHaveCartCount(1);
    }
}