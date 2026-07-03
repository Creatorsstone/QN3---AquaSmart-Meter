import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SmartMeterTest {
    
    @Test
    public void testLoadTokenReopensValve() {
        
        // Start with a closed valve (0 credit)
        SmartMeter meter = new SmartMeter("M101", 0);

        // Ensure valve is closed
        meter.recordConsumption(1.0); 
        
        // Load fresh token
        meter.loadToken(500.0); 
        assertTrue("Valve must re-open after loading a token", meter.isValveOpen());
    }

    @Test
    public void testExhaustedCreditClosesValve() {

        // Start with 40 UGX (less than the 50 UGX cost for 1 Litre)
        SmartMeter meter = new SmartMeter("M102", 40.0);
        
        // Attempt to consume 1L (50 UGX)
        meter.recordConsumption(1.0); 
        assertFalse("Valve must close when credit falls to or below zero", meter.isValveOpen());
        assertEquals(0.0, meter.getCreditBalance(), 0.001);
    }
}