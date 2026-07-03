// Defining SmartMeter

public class SmartMeter {
    // Private fields as specified 
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    // Constructor: Takes meterId and credit, sets valve open 
    public SmartMeter(String meterId, double creditBalance) {
        this.meterId = meterId;
        this.creditBalance = creditBalance;
        this.valveOpen = true;
    }

    // loadToken: Adds credit, ensures valve is open, returns balance 
    public double loadToken(double amount) {
        this.creditBalance += amount;

        // Re-open valve if closed
        this.valveOpen = true; 
        return this.creditBalance;
    }

    // recordConsumption: Cost is 50/L. Closes valve if credit hits 0 
    public boolean recordConsumption(double litres) {
        double cost = litres * 50.0;
        
        // Block request if already disconnected
        if (!valveOpen || creditBalance <= 0) {
            this.valveOpen = false;
            return false;
        }

        this.creditBalance -= cost;

        // If credit is exhausted, cap at 0 and shut valve 
        if (this.creditBalance <= 0) {
            this.creditBalance = 0;
            this.valveOpen = false;
        }
        
        return true;
    }

    // Accessor methods for testing purposes 
    public boolean isValveOpen() { return valveOpen; }
    public double getCreditBalance() { return creditBalance; }
}