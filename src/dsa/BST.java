package dsa;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;
import models.Event;

class Node {

    Event event;
    Node left,right;

    Node(Event event) {
        this.event = event;
    }
}

public class BST {

    Node root;

    public Node insert(Node root, Event e) {

        if(root == null)
            return new Node(e);

        if(e.getId() < root.event.getId())
            root.left = insert(root.left,e);

        else
            root.right = insert(root.right,e);

        return root;
    }

    public void addEvent(Event e) {
        root = insert(root,e);
    }

    public void inorder(Node root) {

        if(root != null) {

            inorder(root.left);

            System.out.println(
                    root.event.getId() +
                    " " +
                    root.event.getName());

            inorder(root.right);
        }
    }

    public void display() {
        inorder(root);
    }
    public void loadEvents() {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader("events.txt"));

            String line;

            while((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id =
                        Integer.parseInt(data[0]);

                String name = data[1];

                int seats =
                        Integer.parseInt(data[2]);

                addEvent(new Event(id,name,seats));
            }

            br.close();

        } catch(Exception e) {

        }
    }
}