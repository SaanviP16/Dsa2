package main;

import java.util.Scanner;

import admin.AdminPortal;
import user.UserPortal;
import storage.LoginSystem;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n===== EVENTSPHERE =====");
            System.out.println("1 Login");
            System.out.println("2 Exit");

            int ch = sc.nextInt();

            if(ch == 1) {

                sc.nextLine();

                System.out.print("Username: ");
                String user = sc.nextLine();

                System.out.print("Password: ");
                String pass = sc.nextLine();

                String role =
                        LoginSystem.login(user,pass);

                if(role == null) {

                    System.out.println("Invalid Login");
                }

                else if(role.equals("ADMIN")) {

                    AdminPortal.adminMenu();
                }

                else {

                    UserPortal.userMenu();
                }
            }

            else {

                System.exit(0);
            }
        }
    }
}