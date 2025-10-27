import java.util.*;

public class PermutationLab {

    // Recursive function to generate permutations
    public static void generatePermutations(String str, int start, int end, Set<String> result) {
        if (start == end) {
            result.add(str);
        } else {
            for (int i = start; i < end; i++) {
                str = swap(str, start, i);
                generatePermutations(str, start + 1, end, result);
                str = swap(str, start, i); // backtrack
            }
        }
    }

    // Utility function to swap characters
    public static String swap(String s, int i, int j) {
        char[] arr = s.toCharArray();
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        return new String(arr);
    }

    // Non-recursive (iterative) permutation using next_permutation algorithm
    public static Set<String> generatePermutationsIterative(String str) {
        Set<String> result = new LinkedHashSet<>();
        char[] arr = str.toCharArray();
        Arrays.sort(arr);
        result.add(new String(arr));

        while (true) {
            int i = arr.length - 2;
            while (i >= 0 && arr[i] >= arr[i + 1]) i--;

            if (i < 0) break;

            int j = arr.length - 1;
            while (arr[j] <= arr[i]) j--;

            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            Arrays.sort(arr, i + 1, arr.length);
            result.add(new String(arr));
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) {
            System.out.println("Error: Input string cannot be empty.");
            return;
        }

        System.out.print("Include duplicates? (yes/no): ");
        boolean includeDuplicates = scanner.nextLine().equalsIgnoreCase("yes");

        // Recursive Execution
        long startRec = System.nanoTime();
        Set<String> recursiveResult = new LinkedHashSet<>();
        generatePermutations(input, 0, input.length(), recursiveResult);
        long endRec = System.nanoTime();

        if (!includeDuplicates) {
            recursiveResult = new LinkedHashSet<>(recursiveResult); // removes duplicates
        }

        // Iterative Execution
        long startItr = System.nanoTime();
        Set<String> iterativeResult = generatePermutationsIterative(input);
        long endItr = System.nanoTime();

        if (!includeDuplicates) {
            iterativeResult = new LinkedHashSet<>(iterativeResult);
        }

        System.out.println("\nPermutations:");
        for (String perm : recursiveResult) System.out.println(perm);

        System.out.println("\nTime taken (recursive): " + (endRec - startRec) / 1_000_000 + " ms");
        System.out.println("Time taken (iterative): " + (endItr - startItr) / 1_000_000 + " ms");
    }
}
