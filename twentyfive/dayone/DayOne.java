package twentyfive.dayone;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class DayOne {
    public static void main(String[] args) {
        //would be nice if these arguments came through the args param but not a big deal
        File puzzleInput = new File("puzzle-input.txt");
        
        try (Scanner myReader = new Scanner(puzzleInput)) {
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                System.out.println(data);
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}
