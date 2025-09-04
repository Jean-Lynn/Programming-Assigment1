package za.ac.seriesapp;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TestUpdateDelete {
    @Test
    public void testUpdateSuccess() {
        Series s = new Series();
        s.CaptureSeries("S020","Old","9","5");
        assertTrue(s.UpdateSeries("S020","NewName","12","6"));
        assertEquals("NewName", s.SearchSeries("S020").SeriesName);
    }

    @Test
    public void testDeleteById() {
        Series s = new Series();
        s.CaptureSeries("S030","ToDelete","8","3");
        assertTrue(s.DeleteSeriesById("S030"));
        assertNull(s.SearchSeries("S030"));
    }
}
