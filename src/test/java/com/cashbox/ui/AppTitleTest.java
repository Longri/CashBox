package com.cashbox.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import java.util.Properties;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.support.StaticListableBeanFactory;
import org.springframework.boot.info.BuildProperties;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Span;

class AppTitleTest {

    private static ObjectProvider<BuildProperties> provider(Map<String, Object> beans) {
        return new StaticListableBeanFactory(beans).getBeanProvider(BuildProperties.class);
    }

    private static ObjectProvider<BuildProperties> version(String version) {
        Properties entries = new Properties();
        entries.setProperty("version", version);
        return provider(Map.of("buildProperties", new BuildProperties(entries)));
    }

    @Test
    void showsVersionBehindName() {
        H1 title = AppTitle.create("navbar-title", version("1.1.0"));

        assertEquals("CashBox v1.1.0", title.getElement().getTextRecursively());
        assertTrue(title.hasClassName("navbar-title"));
        Span label = (Span) title.getChildren().filter(Span.class::isInstance).findFirst().orElseThrow();
        assertEquals("app-version", label.getId().orElse(null));
    }

    @Test
    void showsOnlyNameWithoutBuildInfo() {
        H1 title = AppTitle.create("login-title", provider(Map.of()));

        assertEquals("CashBox", title.getElement().getTextRecursively());
        assertEquals(0, title.getChildren().count());
    }
}
