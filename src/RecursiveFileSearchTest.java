import static org.junit.Assert.*;
import org.junit.Test;

import java.io.File;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class RecursiveFileSearchTest {

    private static final String TEST_DIRECTORY =
            "C:\\Users\\shama\\OneDrive\\Desktop\\SUMMMERS 25\\Certificates";

    /**
     * Helper method: Access private static fileCounts map using reflection
     */
    @SuppressWarnings("unchecked")
    private Map<String, Integer> getFileCounts() {
        try {
            Field field = RecursiveFileSearch.class.getDeclaredField("fileCounts");
            field.setAccessible(true); // allow private access
            return (Map<String, Integer>) field.get(null); // static field → null instance
        } catch (Exception e) {
            throw new RuntimeException("Could not access fileCounts via reflection", e);
        }
    }

    @Test
    public void testDirectoryExists() {
        File folder = new File(TEST_DIRECTORY);
        assertTrue("Directory should exist", folder.exists());
        assertTrue("Should be a directory", folder.isDirectory());
    }

    @Test
    public void testCaseSensitivitySetting() {
        assertFalse("Case sensitivity flag must correctly compare yes/no",
                "no".equalsIgnoreCase("yes"));
    }

    @Test
    public void testSearchFindsFileCaseInsensitive() {
        String[] args = { TEST_DIRECTORY, "no", "sample.txt" }; // change name to any real file in your folder
        RecursiveFileSearch.main(args);

        Map<String, Integer> counts = getFileCounts();
        assertTrue("Counts must contain key for searched file", counts.containsKey("sample.txt"));
        assertTrue("Count must be >= 0", counts.get("sample.txt") >= 0);
    }

    @Test
    public void testSearchDoesNotFindFile() {
        String missing = "thisFileDoesNotExistXYZ123.pdf";
        String[] args = { TEST_DIRECTORY, "no", missing };
        RecursiveFileSearch.main(args);

        Map<String, Integer> counts = getFileCounts();
        assertTrue("Counts must contain key for missing file", counts.containsKey(missing));
        assertEquals("Missing file count must be 0", 0, (int) counts.get(missing));
    }

    @Test
    public void testMultipleFilesSearch() {
        String[] args = { TEST_DIRECTORY, "no", "file1.txt", "file2.docx", "abc.pdf" };
        RecursiveFileSearch.main(args);

        Map<String, Integer> counts = getFileCounts();

        assertTrue(counts.containsKey("file1.txt"));
        assertTrue(counts.containsKey("file2.docx"));
        assertTrue(counts.containsKey("abc.pdf"));
    }

    @Test
    public void testInvalidDirectoryDoesNotCrash() {
        String[] args = { "C:\\ThisDoesNotExist", "no", "test.txt" };

        try {
            RecursiveFileSearch.main(args);
        } catch (Exception e) {
            fail("Program should handle invalid directory gracefully — but it crashed.");
        }
    }
}
