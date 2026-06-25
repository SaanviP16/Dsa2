package storage;

import java.io.*;
import java.util.*;

public class LoginSystem {

    public static String login(String username,
                               String password) {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader("users.txt"));

            String line;

            while((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if(data[0].equals(username)
                        && data[1].equals(password)) {

                    br.close();
                    return data[2];
                }
            }

            br.close();

        } catch(Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
