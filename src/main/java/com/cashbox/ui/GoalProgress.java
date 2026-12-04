package com.cashbox.ui;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collection;
import java.util.Locale;

import com.vaadin.flow.component.progressbar.ProgressBar;

/**
 * Fortschrittsbalken eines Sparziels, dessen Länge zum Zielbetrag passt.
 * <p>
 * Das größte Ziel der Liste bekommt die volle Breite, kleinere Ziele entsprechend kürzere Balken.
 * Die Füllung zeigt weiterhin den Anteil am eigenen Ziel. So sieht man auf einen Blick, wo absolut
 * am wenigsten fehlt (kurzer leerer Rest) und welches Ziel sich als Nächstes abschließen ließe.
 */
final class GoalProgress {

    private GoalProgress() {
    }

    /** Größter Zielbetrag der Liste; Bezugsgröße für die Balkenlänge. */
    static BigDecimal largestTarget(Collection<BigDecimal> targets) {
        return targets.stream().max(BigDecimal::compareTo).orElse(BigDecimal.ZERO);
    }

    /** Balken mit Füllung {@link #progress} und Breite {@link #share} (in Prozent der Zeile). */
    static ProgressBar bar(BigDecimal assigned, BigDecimal target, BigDecimal largestTarget) {
        ProgressBar bar = new ProgressBar(0, 1, progress(assigned, target));
        bar.addClassName("goal-progress");
        bar.setWidth(String.format(Locale.ROOT, "%.2f%%", share(target, largestTarget) * 100));
        return bar;
    }

    /** Fortschritt für die {@link ProgressBar}: 0 bis 1, bei Überfüllung gedeckelt. */
    static double progress(BigDecimal assigned, BigDecimal target) {
        return target.signum() > 0
                ? assigned.divide(target, 4, RoundingMode.HALF_UP).min(BigDecimal.ONE).doubleValue()
                : 0;
    }

    /** Länge des Balkens relativ zum größten Ziel: 0 bis 1. */
    static double share(BigDecimal target, BigDecimal largestTarget) {
        return largestTarget.signum() > 0 && target.signum() > 0
                ? target.divide(largestTarget, 4, RoundingMode.HALF_UP).min(BigDecimal.ONE).doubleValue()
                : 0;
    }
}
