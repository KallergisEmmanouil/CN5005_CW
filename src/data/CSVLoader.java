package src.data;

import java.io.BufferedReader;
import java.io.FileReader;

public class CSVLoader {

    public String readFile() {

        String line = "";
        String splitBy = ",";
        StringBuilder result = new StringBuilder();

        try(BufferedReader br = new BufferedReader(new FileReader("Data/Operations.csv"))) {


                while((line = br.readLine()) != null) {

                    String[] s = line.split(splitBy);

                    for(String value : s) {
                        result.append("[").append(value).append("] ");
                    }
                    result.append("\n");
                }
        } catch(Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        return result.toString();
    }
}
