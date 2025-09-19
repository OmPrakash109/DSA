package Read_Write_LogFile;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class CountNoOfRequestsByEachHostname {

    public static void main(String[] args) {
        // Read input filename from standard input
        try (Scanner scanner = new Scanner(System.in)) {
            String inputFilename = scanner.nextLine().trim();

            // Process the log file
            processLogFile(inputFilename);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void processLogFile(String filename) {
        // Map to store hostname and request count
        Map<String, Integer> requestCounts = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;

            // Read the file line by line
            while ((line = br.readLine()) != null) {
                // Extract the hostname (first word in the line)
                String hostname = line.split(" ")[0];

                // Increment the count for this hostname
                requestCounts.put(hostname, requestCounts.getOrDefault(hostname, 0) + 1);
            }
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
            return;
        }

        // Create the output filename
        String outputFilename = "records_" + filename;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outputFilename))) {
            // Write each hostname and its count to the output file
            for (Map.Entry<String, Integer> entry : requestCounts.entrySet()) {
                bw.write(entry.getKey() + " " + entry.getValue());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error writing the output file: " + e.getMessage());
        }
    }
}

