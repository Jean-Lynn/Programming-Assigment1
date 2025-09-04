
package za.ac.seriesapp;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TestSearch {
   @Test
    public void testSearchFound() {
        Series s = new Series();
        s.CaptureSeries("S010","Found Show","10","8");
        assertNotNull(s.SearchSeries("S010"));
    }

    @Test
    public void testSearchNotFound() {
        Series s = new Series();
        assertNull(s.SearchSeries("NOID"));
    }
}
    

