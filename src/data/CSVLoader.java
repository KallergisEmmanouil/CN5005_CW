CSVLOADER package src.data;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class CSVLoader {

    public ArrayList<ArrayList<Object>> readFile() {

        ArrayList<ArrayList<Object>> values = new ArrayList<>();

        String line;
        String splitBy = ",";

        try(BufferedReader br = new BufferedReader(new FileReader("Data/Operations.csv"))) {

            br.readLine();  //Skips first row

            while((line = br.readLine()) != null) {

                String[] columns = line.split(splitBy, -1);

                ArrayList<Object> rows = new ArrayList<>();

                rows.add(columns[0].trim());
                
                rows.add(columns[1].trim().isEmpty() ? 0 : Integer.parseInt(columns[1].trim()));
                rows.add(columns[2].trim().isEmpty() ? 0 : Integer.parseInt(columns[2].trim()));
                values.add(rows);
            }
        } catch(Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        return values;
    }
}