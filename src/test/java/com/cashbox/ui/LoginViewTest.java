package com.cashbox.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.info.BuildProperties;
import org.springframework.boot.test.context.SpringBootTest;

import com.vaadin.browserless.SpringBrowserlessTest;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.login.LoginForm;

@SpringBootTest
class LoginViewTest extends SpringBrowserlessTest {

    @Autowired BuildProperties build;

    @Test
    void anonymousSeesLoginForm() {
        navigate(LoginView.class);
        assertEquals("login", $(LoginForm.class).single().getAction());
    }

    @Test
    void showsLogoAboveNameWithVersion() {
        navigate(LoginView.class);
        assertEquals(AppLogo.SRC, $(Image.class).single().getSrc());
        assertEquals("CashBox v" + build.getVersion(), $(H1.class).single().getElement().getTextRecursively());
    }

    @Test
    void loginIsShownWithoutMainLayout() {
        navigate(LoginView.class);
        assertTrue($(MainLayout.class).all().isEmpty(), "Login-Seite darf nicht im Hauptlayout liegen");
    }

    @Test
    void anonymousCannotOpenDashboard() {
        assertThrows(Exception.class, () -> navigate(DashboardView.class));
    }
}
