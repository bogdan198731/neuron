package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Helper for reading CSV files.
 */
public final class CsvHelper {

    private CsvHelper() {
        // utility class
    }

    /**
     * Reads a CSV file using a comma as separator.
     *
     * @param filePath path to the CSV file
     * @return an array of rows, where each row is an array of its values
     * @throws IOException if the file cannot be read
     */
    public static String[][] readCsv(String filePath) throws IOException {
        return readCsv(filePath, ',');
    }

    /**
     * Reads a CSV file and adds each row to an array.
     * Supports quoted values ("a, b"), escaped quotes ("") and line breaks inside quotes.
     *
     * @param filePath  path to the CSV file
     * @param separator the column separator, e.g. ',' or ';'
     * @return an array of rows, where each row is an array of its values
     * @throws IOException if the file cannot be read
     */
    public static String[][] readCsv(String filePath, char separator) throws IOException {
        List<String[]> rows = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(Path.of(filePath), StandardCharsets.UTF_8)) {
            List<String> fields = new ArrayList<>();
            StringBuilder field = new StringBuilder();
            boolean inQuotes = false;
            String line;

            while ((line = reader.readLine()) != null) {
                // Remove the byte order mark that Excel adds to UTF-8 files
                if (rows.isEmpty() && fields.isEmpty() && line.startsWith("﻿")) {
                    line = line.substring(1);
                }

                // Skip empty lines that are not part of a quoted value
                if (!inQuotes && line.isEmpty()) {
                    continue;
                }

                for (int i = 0; i < line.length(); i++) {
                    char c = line.charAt(i);

                    if (inQuotes) {
                        if (c == '"') {
                            if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                                field.append('"'); // escaped quote
                                i++;
                            } else {
                                inQuotes = false;
                            }
                        } else {
                            field.append(c);
                        }
                    } else if (c == '"') {
                        inQuotes = true;
                    } else if (c == separator) {
                        fields.add(field.toString());
                        field.setLength(0);
                    } else {
                        field.append(c);
                    }
                }

                if (inQuotes) {
                    // Value continues on the next line
                    field.append('\n');
                } else {
                    fields.add(field.toString());
                    field.setLength(0);
                    rows.add(fields.toArray(new String[0]));
                    fields.clear();
                }
            }

            // File ended inside an unclosed quote: keep what was read
            if (inQuotes) {
                fields.add(field.toString());
                rows.add(fields.toArray(new String[0]));
            }
        }

        return rows.toArray(new String[0][]);
    }
}
