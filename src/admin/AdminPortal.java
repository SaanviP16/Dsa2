package admin;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;

import dsa.Activityselection;
import dsa.BST;
import dsa.Dijkstra;
import dsa.EventGraph;
import dsa.Knapsack;
import dsa.LIS;
import dsa.QuickSort;
import dsa.SegmentTree;
import models.Event;
import models.PopularEvent;
import storage.Filemanager;

public class AdminPortal {

    static BST bst = new BST();

    public static void adminMenu() {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n--- ADMIN ---");
            System.out.println("1 Add Event");
            System.out.println("2 View Events");
            System.out.println("3 View History");
            System.out.println("4 Registration Analytics");
            System.out.println("5 Venue Connectivity");
            System.out.println("6 Shortest Route Analysis");
           
            System.out.println("7 Event Session Scheduling");
            System.out.println("8 Resource Allocation");
          
            System.out.println("9 logout");
            int ch = sc.nextInt();

            switch(ch) {

                case 1:

                    System.out.print("ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Seats: ");
                    int seats = sc.nextInt();

                    Event e =
                            new Event(id,name,seats);

                    bst.addEvent(e);
                    Filemanager.saveEvent(e.toString());
                    Filemanager.saveHistory(
                            "Admin Added Event "
                                    + id);

                    System.out.println("Added");

                    break;

                case 2:

                    bst.display();
Filemanager.viewEvents();
                    break;

                case 3:

                    Filemanager.viewHistory();

                    break;
                case 4:

                    int[] monthly =
                            {20,35,40,50,25,30};

                    SegmentTree st =
                            new SegmentTree(monthly);

                    System.out.println(
                            "0-Jan");

                    System.out.println(
                            "1-Feb");

                    System.out.println(
                            "2-Mar");

                    System.out.println(
                            "3-Apr");

                    System.out.println(
                            "4-May");

                    System.out.println(
                            "5-Jun");

                    System.out.print(
                            "Start Month: ");

                    int l =
                            sc.nextInt();

                    System.out.print(
                            "End Month: ");

                    int r =
                            sc.nextInt();

                    System.out.println(
                            "Total Registrations = "
                                    +
                                    st.getSum(l,r));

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

                    try {

                        ArrayList<String> names =
                                new ArrayList<>();

                        ArrayList<Integer> weights =
                                new ArrayList<>();

                        ArrayList<Integer> values =
                                new ArrayList<>();

                        BufferedReader br =
                                new BufferedReader(
                                        new FileReader(
                                                "resources.txt"));

                        String line;

                        while((line = br.readLine())
                                != null) {

                            String[] data =
                                    line.split(",");

                            names.add(data[0]);

                            int cost =
                                    Integer.parseInt(
                                            data[1]);

                            int registrations =
                                    Integer.parseInt(
                                            data[2]);

                            weights.add(cost);

                            values.add(
                                    registrations * 10);
                        }

                        br.close();

                        int weight[] =
                                new int[weights.size()];

                        int value[] =
                                new int[values.size()];

                        for(int i=0;
                            i<weights.size();
                            i++) {

                            weight[i] =
                                    weights.get(i);

                            value[i] =
                                    values.get(i);
                        }

                        System.out.print(
                                "Enter Budget: ");

                        int budget =
                                sc.nextInt();

                        String resourceNames[] =
                                names.toArray(
                                        new String[0]);

                        Knapsack.printSelectedResources(
                                budget,
                                weight,
                                value,
                                resourceNames,
                                value.length);
                    }

                    catch(Exception ex) {

                        ex.printStackTrace();
                    }

                    

                    break;
                
                case 9:
                    return;
            }
        }
    }
}