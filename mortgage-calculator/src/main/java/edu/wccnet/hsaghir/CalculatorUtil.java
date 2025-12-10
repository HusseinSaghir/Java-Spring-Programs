package edu.wccnet.hsaghir;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculatorUtil {

    
     // Rounds a double value to the specified number of decimal places
     
    public static double round(double value, int places) {
        if (places < 0) throw new IllegalArgumentException("Places must be non-negative");
        
        BigDecimal bd = new BigDecimal(Double.toString(value));
        bd = bd.setScale(places, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }

    
     // Validates if a value is positive
     
    public static boolean isPositive(double value) {
        return value > 0;
    }

    
     // Validates if a value is non-negative
     
    public static boolean isNonNegative(double value) {
        return value >= 0;
    }

   
    public static String formatCurrency(double value) {
        return String.format("$%.2f", value);
    }

   
    public static String formatPercentage(double value) {
        return String.format("%.4f%%", value * 100);
    }
}