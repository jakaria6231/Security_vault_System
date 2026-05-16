package cybervault;
import java.io.*;

public class loginStore {
    private String targetFile;

    // The constructor captures the specific file path belonging to this user
    public loginStore(String fileName){
        this.targetFile = fileName;
    }

    public void saveLogin(String platform, String user, String pass) {
        try (FileWriter fw = new FileWriter(targetFile, true); // Appends data directly into user's file
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            out.println(platform + "|" + user + "|" + pass);
            System.out.println("Credential saved successfully to your Vault file!");

        } catch (IOException e) {
            System.out.println("An error occurred while saving credential: " + e.getMessage());
        }
    }
}