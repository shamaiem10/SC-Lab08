import java.io.File;
import java.util.HashMap;

/**
 * This program recursively searches for one or more files inside a directory.
 * It supports case-sensitive and case-insensitive search modes and counts how
 * many times each file is found.
 *
 * Usage:
 * java RecursiveFileSearch "C:\Users\shama\Desktop\Folder" no file1.txt file2.pdf
 */
public class RecursiveFileSearch {

    private static HashMap<String, Integer> fileCounts = new HashMap<>();
    private static boolean caseSensitive;

    public static void main(String[] args) {

        // Validate arguments
        if (args.length < 3) {
            System.out.println("Usage: java RecursiveFileSearch <directory> <case-sensitive: yes/no> <file1> <file2> ...");
            return;
        }

        File directory = new File(args[0]);

        // Error handling for invalid directory
        if (!directory.exists() || !directory.isDirectory()) {
            System.out.println("Error: The specified directory does not exist.");
            return;
        }

        // Set case sensitivity
        caseSensitive = args[1].equalsIgnoreCase("yes");

        // Initialize counts to zero for each file name
        for (int i = 2; i < args.length; i++) {
            fileCounts.put(args[i], 0);
        }

        // Start recursive search
        search(directory, args);

        // Display summary
        System.out.println("\n===== Search Summary =====");
        for (String fileName : fileCounts.keySet()) {
            int count = fileCounts.get(fileName);
            if (count == 0)
                System.out.println(fileName + " → Not Found");
            else
                System.out.println(fileName + " → Found " + count + " time(s)");
        }
    }

    /**
     * Recursively searches folders and counts matching file names.
     */
    private static void search(File directory, String[] args) {

        File[] files = directory.listFiles();
        if (files == null) return;

        for (File item : files) {

            if (item.isFile()) {
                for (int i = 2; i < args.length; i++) {

                    String targetName = args[i];

                    String currentFileName = caseSensitive ? item.getName() : item.getName().toLowerCase();
                    String targetFileName = caseSensitive ? targetName : targetName.toLowerCase();

                    // Compare file names
                    if (currentFileName.equals(targetFileName)) {
                        System.out.println("Found: " + item.getAbsolutePath());
                        fileCounts.put(targetName, fileCounts.get(targetName) + 1);
                    }
                }
            }

            // Recursive call for subdirectories
            else if (item.isDirectory()) {
                search(item, args);
            }
        }
    }
}
