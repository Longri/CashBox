package com.cashbox.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.vaadin.flow.component.progressbar.ProgressBar;

class GoalProgressTest {

    private static BigDecimal amount(String value) {
        return new BigDecimal(value);
    }

    @Test
    void largestTargetIsTheMaximum() {
        assertEquals(amount("1000"), GoalProgress.largestTarget(List.of(amount("200"), amount("1000"), amount("50"))));
        assertEquals(BigDecimal.ZERO, GoalProgress.largestTarget(List.of()));
    }

    @Test
    void shareIsRelativeToLargestTarget() {
        assertEquals(1.0, GoalProgress.share(amount("1000"), amount("1000")));
        assertEquals(0.25, GoalProgress.share(amount("250"), amount("1000")));
        assertEquals(0.0, GoalProgress.share(amount("250"), BigDecimal.ZERO));
    }

    @Test
    void progressIsCappedAtFull() {
        assertEquals(0.5, GoalProgress.progress(amount("50"), amount("100")));
        assertEquals(1.0, GoalProgress.progress(amount("150"), amount("100")));
        assertEquals(0.0, GoalProgress.progress(amount("10"), BigDecimal.ZERO));
    }

    @Test
    void barWidthFollowsTargetAndFillFollowsOwnProgress() {
        ProgressBar largest = GoalProgress.bar(amount("100"), amount("1000"), amount("1000"));
        assertEquals("100.00%", largest.getWidth());
        assertEquals(0.1, largest.getValue());

        ProgressBar small = GoalProgress.bar(amount("180"), amount("200"), amount("1000"));
        assertEquals("20.00%", small.getWidth());
        assertEquals(0.9, small.getValue());
    }
}
