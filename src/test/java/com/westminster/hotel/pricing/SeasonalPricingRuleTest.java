package com.westminster.hotel.pricing;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.westminster.hotel.model.DoubleRoom;
import com.westminster.hotel.model.SingleRoom;
import com.westminster.hotel.model.Suite;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SeasonalPricingRuleTest {

    private SeasonalPricingRule seasonalRule;
    private StandardPricingRule standardRule;

    @BeforeEach
    void setUp() {
        SeasonalPricingProperties props = new SeasonalPricingProperties();
        props.setPeakMultiplier(1.25);
        props.setPeakMonths(List.of(Month.JUNE, Month.JULY, Month.AUGUST, Month.DECEMBER));
        seasonalRule = new SeasonalPricingRule(props);
        standardRule = new StandardPricingRule();
    }

    @Test
    void offPeakSingleRoomUsesBaseRate() {
        SingleRoom room = new SingleRoom(1L, 1L, "101", 80.0);
        double total = seasonalRule.calculateTotal(room, LocalDate.of(2026, 3, 1), LocalDate.of(2026, 3, 4));
        assertEquals(240.0, total);
    }

    @Test
    void peakSeasonDoubleRoomAppliesMultiplier() {
        DoubleRoom room = new DoubleRoom(2L, 1L, "102", 100.0);
        double total = seasonalRule.calculateTotal(room, LocalDate.of(2026, 7, 1), LocalDate.of(2026, 7, 3));
        assertEquals(312.5, total);
    }

    @Test
    void staySpanningOffPeakAndPeakAppliesMultiplier() {
        Suite suite = new Suite(3L, 1L, "201", 100.0);
        double total = seasonalRule.calculateTotal(suite, LocalDate.of(2026, 5, 31), LocalDate.of(2026, 6, 2));
        assertEquals(375.0, total);
    }

    @Test
    void standardPricingRuleIgnoresPeakSeason() {
        DoubleRoom room = new DoubleRoom(2L, 1L, "102", 100.0);
        double total = standardRule.calculateTotal(room, LocalDate.of(2026, 7, 1), LocalDate.of(2026, 7, 3));
        assertEquals(250.0, total);
    }
}
