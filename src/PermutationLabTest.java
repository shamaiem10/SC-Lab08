import static org.junit.Assert.*;
import org.junit.Test;

import java.util.Set;
import java.util.LinkedHashSet;

public class PermutationLabTest {

    @Test
    public void testSwapFunction() {
        String result = PermutationLab.swap("abc", 0, 2);
        assertEquals("cba", result);
    }

    @Test
    public void testRecursivePermutationsCountForABC() {
        Set<String> result = new LinkedHashSet<>();
        PermutationLab.generatePermutations("abc", 0, 3, result);
        assertEquals("There should be 6 permutations for 'abc'", 6, result.size());
    }

    @Test
    public void testRecursivePermutationsForAB() {
        Set<String> result = new LinkedHashSet<>();
        PermutationLab.generatePermutations("ab", 0, 2, result);

        assertTrue(result.contains("ab"));
        assertTrue(result.contains("ba"));
        assertEquals("There should be 2 permutations for 'ab'", 2, result.size());
    }

    @Test
    public void testIterativePermutationsCountForABC() {
        Set<String> result = PermutationLab.generatePermutationsIterative("abc");
        assertEquals("Iterative should also produce 6 permutations for 'abc'", 6, result.size());
    }

    @Test
    public void testRecursiveAndIterativeMatch() {
        Set<String> recursive = new LinkedHashSet<>();
        PermutationLab.generatePermutations("abc", 0, 3, recursive);

        Set<String> iterative = PermutationLab.generatePermutationsIterative("abc");

        assertEquals("Recursive and Iterative results should match", recursive, iterative);
    }

    @Test
    public void testDuplicateHandling() {
        Set<String> result = new LinkedHashSet<>();
        PermutationLab.generatePermutations("aab", 0, 3, result);

        // Unique permutations of "aab":
        // "aab", "aba", "baa"
        assertEquals("Duplicates should not create extra permutations", 3, result.size());
        assertTrue(result.contains("aab"));
        assertTrue(result.contains("aba"));
        assertTrue(result.contains("baa"));
    }
}
