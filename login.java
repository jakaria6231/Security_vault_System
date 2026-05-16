package cybervault;
import java.io.File;
import java.util.Scanner;

public class login {

    // Converted constructor framework to a method that can loop seamlessly
    public void showMenu(String userFile) {
        Scanner sc = new Scanner(System.in);
        loginStore store = new loginStore(userFile); // Create storage engine bounded to this file

        while (true) {
            System.out.println("\n-----------------------" + "\n" + "      VAULT MENU      " + "\n" + "------------------------");
            System.out.println("1. View All Saved Credentials");
            System.out.println("2. Add New Credential");
            System.out.println("3. File info");
            System.out.println("4. Logout to Main Menu");

            System.out.print("Select an option (1-4): ");
            int l = sc.nextInt();
            sc.nextLine(); // Clear buffer

            switch (l) {
                case 1:
                    System.out.println("\n---- SAVED CREDENTIALS ----");
                    try (Scanner reader = new Scanner(new File(userFile))) {
                        int count = 1;
                        while(reader.hasNextLine()){
                            String line = reader.nextLine();
                            String[] data = line.split("\\|");
                            if(data.length == 3) {
                                System.out.println(count + ". Platform: " + data[0] + " | User/Email: " + data[1] + " | Pass: " + data[2]);
                                count++;
                            }
                        }
                        if(count == 1) System.out.println("No credentials stored yet.");
                    } catch (Exception e) {
                        System.out.println("Could not read vault file.");
                    }
                    break;

                case 2:
                    System.out.println("\n---- ADD NEW CREDENTIAL ----");
                    System.out.print("Enter Platform/Website: ");
                    String platform = sc.nextLine();
                    System.out.print("Enter Username/Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Password: ");
                    String pass = sc.nextLine();

                    // Saves directly into the specific file path established on login
                    store.saveLogin(platform, email, pass);
                    break;

                case 3:
                    File f = new File(userFile);
                    System.out.println("\n---- FILE INFO ----");
                    System.out.println("File Location: " + f.getAbsolutePath());
                    System.out.println("Size: " + f.length() + " bytes");
                    break;

                case 4:
                    System.out.println("Locking vault... Returning to login screen.");
                    return; // Exits the showMenu loop, sending execution back to Main.java

                default:
                    System.out.println("Invalid selection.");
            }
        }
    }
}