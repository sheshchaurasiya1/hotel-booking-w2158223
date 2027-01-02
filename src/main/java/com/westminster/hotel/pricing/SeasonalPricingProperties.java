package com.westminster.hotel.pricing;

import java.time.Month;
import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "hotel.pricing")
public class SeasonalPricingProperties {
    private double peakMultiplier = 1.25;
    private List<Month> peakMonths = List.of(Month.JUNE, Month.JULY, Month.AUGUST, Month.DECEMBER);

    public double getPeakMultiplier() { return peakMultiplier; }
    public void setPeakMultiplier(double peakMultiplier) { this.peakMultiplier = peakMultiplier; }

    public List<Month> getPeakMonths() { return peakMonths; }
    public void setPeakMonths(List<Month> peakMonths) { this.peakMonths = peakMonths; }
}
