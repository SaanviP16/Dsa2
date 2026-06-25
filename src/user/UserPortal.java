package user;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;

import dsa.Activityselection;
import dsa.Dijkstra;
import dsa.EventGraph;
import dsa.Knapsack;
import dsa.QuickSort;
import models.PopularEvent;
import storage.Filemanager;

public class UserPortal {

    public static void userMenu() {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n====================");
            System.out.println("     USER PORTAL");
            System.out.println("====================");
            System.out.println("1. View Events");
            System.out.println("2. Search Event");
            System.out.println("3. Register Event");
            System.out.println("4. View My Registrations");
            
            System.out.println("5. Venue Connectivity");
            System.out.println("6.Shortest Route Analysis");
           
            System.out.println("7.Event Session Scheduling");
            
            System.out.println("8. Give Feedback");
            System.out.println("9. Logout");

            System.out.print("Enter Choice: ");

            int ch = sc.nextInt();

            switch(ch) {

                case 1:

                    System.out.println("Displaying Events...");
                    // BST Display Method
                    Filemanager.viewEvents();
                    break;

                case 2:

                    System.out.print("Enter Event ID: ");
                    int searchId = sc.nextInt();

                    System.out.println(
                            "Searching Event " +
                                    searchId);

                    // BST Search Method
                    Filemanager.searchEvent(searchId);

                    break;

                case 3:

                    System.out.print("Enter Event ID: ");

                    int id = sc.nextInt();

                    Filemanager.registerEvent(
                            "john",
                            id);

                    Filemanager.saveHistory(
                            "User Registered Event "
                                    + id);

                    System.out.println(
                            "Registration Successful");

                    break;

                case 4:

                    System.out.println(
                            "My Registrations");

                    Filemanager.viewRegistrations();

                    break;
                case 5:

                    EventGraph graph =
                            new EventGraph(5);

                    graph.addEdge(0,1);
                    graph.addEdge(0,2);
                    graph.addEdge(1,4);
                    graph.addEdge(2,3);
                    graph.addEdge(3,4);

                    System.out.println(
                            "\n0 Auditorium");

                    System.out.println(
                            "1 Library");

                    System.out.println(
                            "2 Cafeteria");

                    System.out.println(
                            "3 Sports Complex");

                    System.out.println(
                            "4 Seminar Hall");
                    System.out.print("Enter Start Venue: ");
                    int start = sc.nextInt();

                    System.out.print("Enter End Venue: ");
                    int end = sc.nextInt();

                    graph.shortestPathBFS(start,end);
                    break;
                
                
                case 6:

                    int graph1[][] = {

                            {0,2,0,6,0},
                            {2,0,3,0,0},
                            {0,3,0,1,4},
                            {6,0,1,0,2},
                            {0,0,4,2,0}
                    };

                    Dijkstra d =
                            new Dijkstra();

                    System.out.println("\n0 Auditorium");
                    System.out.println("1 Library");
                    System.out.println("2 Cafeteria");
                    System.out.println("3 Sports Complex");
                    System.out.println("4 Seminar Hall");

                    System.out.print("Enter Source: ");
                    int src = sc.nextInt();

                    System.out.print("Enter Destination: ");
                    int dest = sc.nextInt();

                    d.shortestPath(graph1,src,dest);

                    break;
               
                case 7:

                    int start1[] =
                            {1,3,0,5,8,5};

                    int finish[] =
                            {2,4,6,7,9,9};

                    Activityselection
                            .selectActivities(
                                    start1,
                                    finish);

                    break;
                
                case 8:

                    sc.nextLine();

                    System.out.print(
                            "Enter Feedback: ");

                    String feedback =
                            sc.nextLine();

                    Filemanager.saveFeedback(
                            "john",
                            feedback);

                    System.out.println(
                            "Feedback Saved");

                    break;
                case 9:

                    return;

                default:

                    System.out.println(
                            "Invalid Choice");
            }
        }
    }
}