package cybervault;
import java.io.*;
import java.util.Scanner;

public class userStore {
    private static final String FILE_NAME = "database.txt";

    public void saveUser(String id, String pass, String file) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            out.println(id + "|" + pass + "|" + file);
            System.out.println("Data saved successfully to " + FILE_NAME);

        } catch (IOException e) {
            System.out.println("An error occurred while saving user mapping.");
        }
    }

    // Changed return type from void to String to pass the location back to Main
    public String checkLogin(String userID, String idPass){
        try {
            File f = new File(FILE_NAME);
            if(!f.exists()) return null;

            Scanner fileScan = new Scanner(f);
            while(fileScan.hasNextLine()){
                String line = fileScan.nextLine(); // Fixed from hasLine()
                String [] parts = line.split("\\|");

                if(parts.length == 3){
                    String storedID = parts[0];
                    String storedPass = parts[1];
                    String storedFile = parts[2];

                    if(storedID.equals(userID) && storedPass.equals(idPass)){
                        fileScan.close();
                        return storedFile; // Return the specific file path!
                    }
                }
            }
            fileScan.close();
        } catch(Exception e){
            System.out.println("Database file reading error.");
        }
        return null;
    }
}