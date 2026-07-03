// Main class to execute and test the SmartMeter logic

public class Main {
    public static void main(String[] args) {

        // Create a SmartMeter instance 
        System.out.println("--- KIS AquaSmart Meter Testing ---");

        // ID and initial credit
        SmartMeter myMeter = new SmartMeter("KIS-101", 120.0); 
        
        System.out.println("Initial Balance: UGX " + myMeter.getCreditBalance());
        System.out.println("Valve Status: " + (myMeter.isValveOpen() ? "OPEN" : "CLOSED"));

    }
}