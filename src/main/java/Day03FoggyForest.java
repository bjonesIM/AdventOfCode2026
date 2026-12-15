package main.java;

import java.io.*;

/**
 * Created by: Ben Jones
 * Date:11/12/2026
 * Time:17:12
 */

public class Day03FoggyForest {

    static String inputFileName = "src/main/resources/data/day3input.txt";

    //static String inputFileName = "src/main/resources/data/day3test.txt";

    // Load the input from a saved text file

    public static void main(String[] args){


        String map = loadStringFromFile(inputFileName);

        int lineLength = map.indexOf("\n"); // 141
        int numRows = map.lastIndexOf("\n") / lineLength; // 141

        String data = map.replaceAll("\n", "");

        int limit = data.length() - 1;





        // Create a Matrix of the individual characters of the String, discarding the new lines

        //int[][] matrix = new int[lineLength][numRows];

        // Find the first '#' on a row. This is the candidate for the top left corner of a potential square.
        // Find the distance to the next '#' on that row. This is the vertex length of the potential square.
        // Then check if the same distance vertically and diagonally is a '#' - This means a square exists
        // If a square exists, count += 1. If not continue.
        // Keep the "top left candidate" '#' and check each other '#' in the row
        // Repeat for each '#' in the row
        // Repeat for each row, except the last one.
        // Add a check to reject and continue to the next row if potential squares are out of bounds.

        int squaresCount = 0;

        //TODO: At present, this does not factor in the multiline nature of the grid.
        //      Need to ensure point 2 is on the same row as point 1

        for (int i = 0; i < data.length(); i++) {
            System.out.println("Checking index: " + i);
            if (i + lineLength > limit){
                System.out.println("\tIndex is on final row. Ending Loop.");
                break;
            }
            if (i+1 % lineLength == 0){
                System.out.println("\tIndex is on edge. Continuing Loop.");
                continue;
            }
            if (data.charAt(i) == '#'){
                System.out.println("\tFirst '#' found.");

                int remainingCharactersOnLine = lineLength - (i % lineLength); //TODO: Fix this

                for (int range = 1; range < remainingCharactersOnLine; range++){

                    int p2Candidate = i + range;

                    if (data.charAt(p2Candidate) == '#'){

                        System.out.println("\tSecond '#' found at index: " + p2Candidate);

                        int p3Candidate = i + (range * lineLength);

                        if (p3Candidate > limit){
                            System.out.println("\t\tCandidate for Third '#' exceeds scope");
                            break;
                        }

                        if (data.charAt(p3Candidate) == '#'){
                            System.out.println("\tThird '#' found at index: " + p3Candidate);
                            int p4Candidate = p3Candidate + range;
                            if (p4Candidate > limit) {
                                System.out.println("\t\tCandidate for Fourth '#' exceeds scope");
                                break;
                            }
                            if (data.charAt(p4Candidate) == '#'){
                                System.out.println("\tFourth '#' found at index: " + p4Candidate);
                                squaresCount++;
                                System.out.println("\tSQUARE COMPLETE! New Square count: " + squaresCount);
                            } else {
                                System.out.println("\t\tNo Fourth '#' at index: " + p4Candidate);
                            }
                        } else {
                            System.out.println("\t\tNo Third '#' at index: " + p3Candidate);
                        }
                    }
                }
            }
        }
        System.out.println("Total Squares: " + squaresCount);

    }

    static String loadStringFromFile(String filePath){

        StringBuilder map = new StringBuilder();
        try {
            File myFile = new File(filePath);
            FileReader fileReader = new FileReader(myFile);

            BufferedReader reader = new BufferedReader(fileReader);

            String line;

            while (( line = reader.readLine()) != null){
                map.append(line).append("\n");
            }

        } catch (IOException e) {
            System.out.println(e.getLocalizedMessage());
        }
        return map.toString();
    }



}
