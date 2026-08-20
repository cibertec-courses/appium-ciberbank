package edu.pe.cibertec.ciberbank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Performable;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.AppiumBy;

public class DesplazarLista implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        AndroidDriver driver = (AndroidDriver) actor.abilityTo(net.serenitybdd.screenplay.abilities.BrowseTheWeb.class).getDriver();


        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollToEnd(1)"
        ));
    }

    public static Performable hastaElFinal() {
        return new DesplazarLista();
    }
}
