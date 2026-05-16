package cybervault;
import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User u = new User();
        userStore storage = new userStore();

        System.out.println("-----------------------" + "\n" +"      <-Welcome->      " + "\n" + "-----------------------");

        while(true) {
            System.out.println("Already have account:" + "\n" + "1. Login");
            System.out.println("Don't have account:" + "\n" + "2. Sign up");
            System.out.println("Do you want to exit:" + "\n" + "3. Exit");

            System.out.print("Select: ");
            int n = sc.nextInt();
            sc.nextLine(); // Clear buffer

            switch (n) {
                case 1:
                    System.out.print("Enter your ID: ");
                    String ID = sc.nextLine();
                    System.out.print("Enter your Master-pass: ");
                    String Password = sc.nextLine();

                    // Capture the user's specific file path returned by checkLogin
                    String userVaultFile = storage.checkLogin(ID, Password);

                    if (userVaultFile != null) {
                        System.out.println("Login successful. Opening Vault....!!");
                        // PASS control to the vault login menu with their specific file
                        login vaultMenu = new login();
                        vaultMenu.showMenu(userVaultFile);
                    } else {
                        System.out.println("Invalid ID or Password! Please try again.");
                    }
                    break;

                case 2:
                    String fileName = "";
                    String Name = "";
                    String Pass = "";
                    try {
                        System.out.println("** UserID must be 8 characters or more, also all characters in lowercase.");
                        System.out.println("** Password must be 8 characters or more, you must give one symbol(!,@,#,$,%,&,*).\n");
                        while (true) {
                            System.out.print("Set your new ID: ");
                            Name = sc.nextLine();
                            if (Name.length() < 8) {
                                System.out.println("UserID must be 8 characters or more..");
                                continue;
                            }
                            u.setUserID(Name);
                            break;
                        }

                        while (true) {
                            System.out.print("Set your new Max-Password: ");
                            Pass = sc.nextLine();
                            if (Pass.length() < 8 || !Pass.matches(".*[!@#$%&*].*")) {
                                System.out.println("* Password must be 8 characters or more, you must give one symbol(!,@,#,$,%,&,*)");
                                continue;
                            }
                            u.setMaxPass(Pass);
                            break;
                        }

                        while (true) {
                            try {
                                System.out.println("Now you have to create a storage file where your data will save..");
                                System.out.println("e.g: C:\\Users\\Desktop\\vault-file.txt\n");
                                System.out.print("Enter your file location & name: ");
                                fileName = sc.nextLine();

                                File f = new File(fileName);
                                if (f.createNewFile()) {
                                    System.out.println("File created successfully....!");
                                } else {
                                    System.out.println("File already exists... using existing file.");
                                }
                                u.setFileName(fileName);
                            } catch (Exception e) {
                                System.out.println("Error creating file. Please verify path permissions.");
                                continue;
                            }

                            storage.saveUser(Name, Pass, fileName);
                            break;
                        }
                    } catch (Exception e) {
                        System.out.println("Error found in signup process.");
                    }
                    break;

                case 3:
                    System.out.println("Exiting... Goodbye!");
                    System.exit(0);

                default:
                    System.out.println("Error! You have to select 1, 2 or 3.");
            }
        }
    }
}