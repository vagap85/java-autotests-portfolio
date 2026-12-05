package ui.pages;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class InventoryPage {

    public InventoryPage shouldBeOpened() {
        $(".inventory_list").shouldBe(Condition.visible);
        return this;
    }

    public InventoryPage shouldHaveItemsCount(int count) {
        $$(".inventory_item").shouldHave(CollectionCondition.size(count));
        return this;
    }

    public InventoryPage addFirstItemToCart() {
        // Кликаем по первой кнопке "Add to cart"
        $$(".inventory_item button").first().click();
        return this;
    }

    public InventoryPage shouldHaveCartCount(int count) {
        // Проверяем бейдж корзины
        $(".shopping_cart_badge").shouldHave(Condition.text(String.valueOf(count)));
        return this;
    }
}