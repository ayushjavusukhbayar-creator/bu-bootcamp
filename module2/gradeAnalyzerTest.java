import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList; 
import java.util.Arrays; 
 
public class gradeAnalyzerTest { 
 
    @Test
    void calculateAverage_returnsZero_whenListIsEmpty() { 
        ArrayList<Integer> scores = new ArrayList<>(); 
        assertEquals(0.0, gradeAnalyzer.calculateAverage(scores)); 
    } 
 
    @Test
    void calculateAverage_returnsCorrectAverage_forTypicalScores() { 
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(80, 90, 100)); 
        assertEquals(90.0, gradeAnalyzer.calculateAverage(scores));
    }
 
    @Test
    void calculateAverage_returnsSingleValue_whenListHasOneItem() { 
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(75)); 
        assertEquals(75.0, gradeAnalyzer.calculateAverage(scores));
    } 
 
    @Test
    void calculateAverage_returnsDouble_notInteger() { 
        // 1 + 2 = 3, divided by 2 = 1.5, not 1
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(1, 2)); 
        assertEquals(1.5, gradeAnalyzer.calculateAverage(scores)); 
    } 
 
    @Test 
    void calculateAverage_handlesAllSameValues() { 
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(88, 88, 88)); 
        assertEquals(88.0, gradeAnalyzer.calculateAverage(scores)); 
    }

    @Test
    void calculateAverage_returnsExactAverage_forTenScores() {
    // Sum = 78 + 85 + 92 + 64 + 89 + 95 + 73 + 88 + 91 + 80 = 835
    // 835 / 10 = 83.5
    ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(
        78, 85, 92, 64, 89, 95, 73, 88, 91, 80
    ));

    double expectedAverage = 83.5;
    double actualAverage = gradeAnalyzer.calculateAverage(scores);

    assertEquals(expectedAverage, actualAverage, 0.001, 
        "The average of the 10 scores should be exactly 83.5.");
    }
}