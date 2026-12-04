package com.cashbox.ui;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.info.BuildProperties;

import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Span;

/**
 * Überschrift „CashBox“ mit der laufenden Version dahinter, z. B. „CashBox v1.1.0“: in der Kopfleiste
 * und auf der Anmeldeseite. So sieht man, welche Version auf dem Server läuft.
 * <p>
 * Die Version stammt aus der {@code pom.xml} (Maven-Ziel {@code build-info}). Fehlt die Datei, etwa
 * beim Start aus der IDE ohne Maven-Build, steht nur der Name da.
 */
final class AppTitle {

    static final String NAME = "CashBox";

    private AppTitle() {
    }

    static H1 create(String className, ObjectProvider<BuildProperties> buildProperties) {
        H1 title = new H1();
        title.addClassName(className);
        String version = version(buildProperties);
        if (version == null) {
            title.setText(NAME);
        } else {
            // Echtes Leerzeichen, damit Screenreader „CashBox v1.1.0“ und nicht „CashBoxv1.1.0“ lesen
            Span versionLabel = new Span(version);
            versionLabel.setId("app-version");
            versionLabel.addClassName("app-version");
            title.add(new Text(NAME + " "), versionLabel);
        }
        return title;
    }

    /** „v“ + Version aus der pom.xml, oder {@code null}, wenn keine Build-Info vorliegt. */
    static String version(ObjectProvider<BuildProperties> buildProperties) {
        BuildProperties build = buildProperties.getIfAvailable();
        return build == null || build.getVersion() == null ? null : "v" + build.getVersion();
    }
}
