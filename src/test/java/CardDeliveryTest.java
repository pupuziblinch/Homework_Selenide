import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.$$;

public class CardDeliveryTest {

    public String generateDate(int days, String pattern) {
        return LocalDate.now().plusDays(days).format(DateTimeFormatter.ofPattern(pattern));
    }

    @Test
    void cardDeliveryTest() {
        open("http://localhost:9999");
        SelenideElement form = $$("form").find(Condition.visible);

        form.$("[data-test-id='city'] input")
                .setValue("Санкт-Петербург");

        SelenideElement dateInput = form.$("[data-test-id='date'] input[type='tel']");
        dateInput.press(Keys.chord(Keys.SHIFT, Keys.HOME, Keys.BACK_SPACE))
                .press(Keys.BACK_SPACE);
        String planningDate = generateDate(5, "dd.MM.yyyy");
        dateInput.setValue(planningDate);

        form.$("[data-test-id='name'] input")
                .setValue("Иванов Иван");

        form.$("[data-test-id='phone'] input")
                .setValue("+79200000000");

        form.$("[data-test-id='agreement']").click();

        $$("button").find(Condition.text("Забронировать")).click();

        $("[data-test-id='notification']")
                .should(Condition.visible, Duration.ofSeconds(15))
                .should(Condition.text("Успешно!"))
                .should(Condition.text("Встреча успешно забронирована на " + planningDate));
    }
}
