package compare;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvValidationException;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class CsvComparator {

    static String file1Path = "/Users/vn58v1g/Desktop/YoutubeLearning/src/main/java/compare/file1.csv";
    static String file2Path = "/Users/vn58v1g/Desktop/YoutubeLearning/src/main/java/compare/file2.csv";
    static String[] compareColumns = {"title", "price", "category_hierarchy", "brand", "color", "size"};
    static String urlColumn = "url";

    public static void main(String[] args) throws IOException, CsvValidationException {
        List<Map<String, String>> file1Data = readCsv(file1Path);
        List<Map<String, String>> file2Data = readCsv(file2Path);

        // Create maps for both files by URL for quick lookup
        Map<String, Map<String, String>> file1ByUrl = new HashMap<>();
        Map<String, Map<String, String>> file2ByUrl = new HashMap<>();
        Map<String, Map<String, String>> file1ByCleanUrl = new HashMap<>();//takes the clean url(removing special characters and converting to lowercase)
        Map<String, Map<String, String>> file2ByCleanUrl = new HashMap<>();

        //indexing the file1 data
        for (Map<String, String> row : file1Data) {
            String originalUrl = row.getOrDefault(urlColumn, "");
            String cleanUrl = cleanString(originalUrl);
            file1ByUrl.put(originalUrl, row);
            if (!cleanUrl.isEmpty()) {
                file1ByCleanUrl.put(cleanUrl, row);
            }
        }

        //indexing the file2 data
        for (Map<String, String> row : file2Data) {
            String originalUrl = row.getOrDefault(urlColumn, "");
            String cleanUrl = cleanString(originalUrl);
            file2ByUrl.put(originalUrl, row);
            if (!cleanUrl.isEmpty()) {
                file2ByCleanUrl.put(cleanUrl, row);
            }
        }

        List<String[]> matchedRows = new ArrayList<>();
        List<String[]> unmatchedRows = new ArrayList<>();

        // Create headers with comment column
        Set<String> headers = new LinkedHashSet<>();
        if (!file1Data.isEmpty()) {
            headers.addAll(file1Data.get(0).keySet());
        }
        headers.add("comment");
        headers.add("match_type");
        String[] headerArray = headers.toArray(new String[0]);

        matchedRows.add(headerArray);
        unmatchedRows.add(headerArray);

        int exactMatched = 0;
        int unmatchedCount = 0;
        Set<String> processedFile2Urls = new HashSet<>();

        // Process file1 records (it will be like primary file)
        for (Map<String, String> row1 : file1Data) {
            String originalUrl1 = row1.getOrDefault(urlColumn, "");
            String cleanUrl1 = cleanString(originalUrl1);

            Map<String, String> row2 = null;
            String matchType = "";

            // Try exact URL match first
            if (file2ByUrl.containsKey(originalUrl1)) {
                row2 = file2ByUrl.get(originalUrl1);
                matchType = "exact_match";
                processedFile2Urls.add(originalUrl1);
            }
            // Try cleaned URL match if exact match not found
            else if (!cleanUrl1.isEmpty() && file2ByCleanUrl.containsKey(cleanUrl1)) {
                row2 = file2ByCleanUrl.get(cleanUrl1);
                matchType = "cleaned_url_match";
                // Find original URL in file2 to mark as processed
                for (String url2 : file2ByUrl.keySet()) {
                    if (cleanString(url2).equals(cleanUrl1)) {
                        processedFile2Urls.add(url2);
                        break;
                    }
                }
            }

            Map<String, String> outputRow = new LinkedHashMap<>(row1);
            List<String> issues = new ArrayList<>();

            if (row2 == null) {
                issues.add("URL not found in file2");
                outputRow.put("comment", String.join(", ", issues));
                outputRow.put("match_type", "url_not_found");
                unmatchedCount++;
                unmatchedRows.add(mapToRow(outputRow, headerArray));
            } else {
                boolean hasIssues = false;
                for (String col : compareColumns) {
                    String val1 = cleanString(row1.getOrDefault(col, ""));
                    String val2 = cleanString(row2.getOrDefault(col, ""));
                    String originalVal1 = row1.getOrDefault(col, "").trim();
                    String originalVal2 = row2.getOrDefault(col, "").trim();

                    // if both empty, consider as match and continue further checks
                    if (originalVal1.isEmpty() && originalVal2.isEmpty()) {
                        continue;
                    } else if (originalVal1.isEmpty()) {
                        issues.add(col + " missing in file1");
                        hasIssues = true;
                    } else if (originalVal2.isEmpty()) {
                        issues.add(col + " missing in file2");
                        hasIssues = true;
                    } else if (!val1.equals(val2)) {
                        issues.add(col + " mismatch (file1: '" + originalVal1 + "' vs file2: '" + originalVal2 + "')");
                        hasIssues = true;
                    }
                }

                outputRow.put("comment", hasIssues ? String.join(", ", issues) : "Matching the attributes values");
                outputRow.put("match_type", matchType);

                if (!hasIssues) {
                    exactMatched++;
                    matchedRows.add(mapToRow(outputRow, headerArray));
                } else {
                    unmatchedCount++;
                    unmatchedRows.add(mapToRow(outputRow, headerArray));
                }
            }
        }

        // Process file2 records that weren't found in file1
        for (Map<String, String> row2 : file2Data) {
            String originalUrl2 = row2.getOrDefault(urlColumn, "");

            if (!processedFile2Urls.contains(originalUrl2)) {
                // This URL from file2 was not found in file1
                Map<String, String> outputRow = new LinkedHashMap<>(row2);
                outputRow.put("comment", "URL exists only in file2, not in file1");
                outputRow.put("match_type", "file2_only");
                unmatchedCount++;
                unmatchedRows.add(mapToRow(outputRow, headerArray));
            }
        }

        // Write output files
        writeCsv("matched.csv", matchedRows);
        writeCsv("unmatched.csv", unmatchedRows);

        // Print statistics
        int totalProcessed = exactMatched + unmatchedCount;
        int totalFile1Records = file1Data.size();
        int totalFile2Records = file2Data.size();

        System.out.println("WALMART COMPETITOR CSV COMPARISON RESULTS");
        System.out.println("File1 records: " + totalFile1Records);
        System.out.println("File2 records: " + totalFile2Records);
        System.out.println("Total processed: " + totalProcessed);
        System.out.println("Exactly matched: " + exactMatched);
        System.out.println("Unmatched/Issues: " + unmatchedCount);

        if (totalProcessed > 0) {
            System.out.printf("Match : %.2f%%\n", (exactMatched * 100.0) / totalProcessed);
            System.out.printf("Issue : %.2f%%\n", (unmatchedCount * 100.0) / totalProcessed);
        }

        System.out.println("\nOutput files created:");
        System.out.println("- matched.csv: Records with perfect matches");
        System.out.println("- unmatched.csv: Records with issues or no matches");
    }

    static List<Map<String, String>> readCsv(String filePath) throws IOException, CsvValidationException {
        List<Map<String, String>> data = new ArrayList<>();
        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            String[] headers = reader.readNext();
            if (headers == null) {
                System.err.println("Warning: Empty file or no headers found in " + filePath);
                return data;
            }

            String[] line;
            int rowNumber = 1;
            while ((line = reader.readNext()) != null) {
                Map<String, String> row = new LinkedHashMap<>();
                for (int i = 0; i < headers.length; i++) {
                    String value = i < line.length ? line[i] : "";
                    row.put(headers[i], value);
                }
                data.add(row);
                rowNumber++;
            }
        } catch (IOException e) {
            System.err.println("Error reading file " + filePath + ": " + e.getMessage());
            throw e;
        }
        return data;
    }

    static void writeCsv(String filePath, List<String[]> rows) throws IOException {
        try (CSVWriter writer = new CSVWriter(new FileWriter(filePath))) {
            writer.writeAll(rows);
            System.out.println("Successfully wrote " + (rows.size() - 1) + " data rows to " + filePath);
        } catch (IOException e) {
            System.err.println("Error writing file " + filePath + ": " + e.getMessage());
            throw e;
        }
    }

    static String cleanString(String input) {
        if (input == null) return "";
        return input.toLowerCase().replaceAll("[^a-z0-9]", "");
    }
    static String[] mapToRow(Map<String, String> map, String[] headers) {
        String[] row = new String[headers.length];
        for (int i = 0; i < headers.length; i++) {
            row[i] = map.getOrDefault(headers[i], "");
        }
        return row;
    }
}