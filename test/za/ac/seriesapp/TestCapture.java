package za.ac.seriesapp;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TestCapture {
    @Test
    public void testValidCapture() {
        Series s = new Series();
        boolean ok = s.CaptureSeries("S001", "Test Show", "12", "10");
        assertTrue(ok);
        assertNotNull(s.SearchSeries("S001"));
    }

    @Test
    public void testInvalidAgeNonNumeric() {
        Series s = new Series();
        assertFalse(s.CaptureSeries("S002", "Bad Age", "abc", "5"));
    }

   @Test
    public void testInvalidAgeOutOfRange() {
        Series s = new Series();
        assertFalse(s.CaptureSeries("S003", "Bad Age", "20", "5"));
    }
}
