package dsa;

public class Activityselection {

    public static void selectActivities(
            int start[],
            int finish[]) {

        System.out.println(
                "\nSelected Sessions:");

        int i = 0;

        System.out.println(
                "(" + start[i] +
                "," +
                finish[i] + ")");

        for(int j=1;
            j<finish.length;
            j++) {

            if(start[j]
                    >=
                    finish[i]) {

                System.out.println(
                        "(" +
                        start[j] +
                        "," +
                        finish[j] +
                        ")");

                i = j;
            }
        }
    }
}
