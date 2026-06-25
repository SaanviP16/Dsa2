package storage;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

import models.PopularEvent;

public class Filemanager {

    public static void saveHistory(String msg) {

        try {

            FileWriter fw =
                    new FileWriter("history.txt", true);

            fw.write(msg + "\n");

            fw.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    public static void saveEvent(String event) {

        try {

            FileWriter fw =
                    new FileWriter("events.txt",true);

            fw.write(event +  "\n");

            fw.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }public static void registerEvent(
            String username,
            int eventId) {

        try {

            FileWriter fw =
                    new FileWriter(
                            "registrations.txt",
                            true);

            fw.write(
                    username +
                    "," +
                    eventId +
                    "\n");

            fw.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }public static void viewHistory() {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    "history.txt"));

            String line;

            while((line =
                    br.readLine()) != null) {

                System.out.println(line);
            }

            br.close();

        } catch(Exception e) {

            System.out.println(
                    "No History Found");
        }
    }public static void saveFeedback(
            String user,
            String feedback) {

        try {

            FileWriter fw =
                    new FileWriter(
                            "feedback.txt",
                            true);

            fw.write(
                    user +
                    "," +
                    feedback +
                    "\n");

            fw.close();

        } catch(Exception e) {

            e.printStackTrace();}
        }
        public static void viewRegistrations() {

            try {

                BufferedReader br =
                        new BufferedReader(
                                new FileReader(
                                        "registrations.txt"));

                String line;

                while((line =
                        br.readLine()) != null) {

                    System.out.println(line);
                }

                br.close();

            } catch(Exception e) {

                System.out.println(
                        "No Registrations Found");
            }
        
    }
        public static PopularEvent[] getPopularEvents() {

            try {

                HashMap<Integer,Integer> count =
                        new HashMap<>();

                BufferedReader br =
                        new BufferedReader(
                                new FileReader(
                                        "registrations.txt"));

                String line;

                while((line =
                        br.readLine()) != null) {

                    String data[] =
                            line.split(",");

                    int eventId =
                            Integer.parseInt(
                                    data[1]);

                    count.put(
                            eventId,
                            count.getOrDefault(
                                    eventId,
                                    0) + 1);
                }

                br.close();

                ArrayList<PopularEvent> list =
                        new ArrayList<>();

                br =
                        new BufferedReader(
                                new FileReader(
                                        "events.txt"));

                while((line =
                        br.readLine()) != null) {

                    String data[] =
                            line.split(",");

                    int eventId =
                            Integer.parseInt(
                                    data[0]);

                    String eventName =
                            data[1];

                    int registrations =
                            count.getOrDefault(
                                    eventId,
                                    0);

                    list.add(
                            new PopularEvent(
                                    eventName,
                                    registrations));
                }

                br.close();

                PopularEvent arr[] =
                        new PopularEvent[
                                list.size()];

                return list.toArray(arr);

            }

            catch(Exception e) {

                e.printStackTrace();
            }

            return new PopularEvent[0];
        }
        public static void searchEvent(int id) {

            try {

                BufferedReader br =
                        new BufferedReader(
                                new FileReader("events.txt"));

                String line;

                boolean found = false;

                while((line = br.readLine()) != null) {

                    String[] data =
                            line.split(",");

                    int eventId =
                            Integer.parseInt(data[0]);

                    if(eventId == id) {

                        System.out.println(
                                "\nEvent Found");

                        System.out.println(
                                "ID: " + data[0]);

                        System.out.println(
                                "Name: " + data[1]);

                        System.out.println(
                                "Seats: " + data[2]);

                        found = true;
                        break;
                    }
                }

                br.close();

                if(!found) {

                    System.out.println(
                            "Event Not Found");
                }

            } catch(Exception e) {

                e.printStackTrace();
            }
        }public static void viewEvents() {

            try {

                BufferedReader br =
                        new BufferedReader(
                                new FileReader("events.txt"));

                String line;

                System.out.println("\nEvents:");

                while((line = br.readLine()) != null) {

                    System.out.println(line);
                }

                br.close();

            } catch(Exception e) {

                System.out.println("No Events Found");
            }
        } 
        
}