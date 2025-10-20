package com.exemplo.plugin.currency;

public class Currency {
    private String id;
    private String displayName;
    private String symbol;
    private double startingBalance;
    private int decimalPlaces;
    private boolean enabled;

    public Currency(String id, String displayName, String symbol, double startingBalance, int decimalPlaces, boolean enabled) {
        this.id = id;
        this.displayName = displayName;
        this.symbol = symbol;
        this.startingBalance = startingBalance;
        this.decimalPlaces = decimalPlaces;
        this.enabled = enabled;
    }

    public String getId() {
        return id;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getSymbol() {
        return symbol;
    }

    public double getStartingBalance() {
        return startingBalance;
    }

    public int getDecimalPlaces() {
        return decimalPlaces;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public String format(double amount) {
        if (decimalPlaces == 0) {
            return symbol + String.format("%.0f", amount);
        }
        return symbol + String.format("%." + decimalPlaces + "f", amount);
    }
}
