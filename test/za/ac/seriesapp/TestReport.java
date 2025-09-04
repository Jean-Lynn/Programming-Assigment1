package za.ac.seriesapp;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TestReport {
    @Test
    public void testReportContents() {
        Series s = new Series();
        s.CaptureSeries("R1","A","10","2");
        s.CaptureSeries("R2","B","12","3");
        String report = s.SeriesReport();
        assertTrue(report.contains("Total Series: 2"));
        assertTrue(report.contains("Total Episodes: 5"));
    }
}
