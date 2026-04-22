
import java.util.*;

class Activity {
    int start, finish;

    Activity(int s, int f) {
        start = s;
        finish = f;
    }
}

public class ACTIVITYSELECTION {

    public static void main(String[] args) {

        System.out.println("Name: RASHI YADAV");
        System.out.println("Roll No: 2401350003\n");

        Activity arr[] = {
            new Activity(1, 2),
            new Activity(3, 4),
            new Activity(0, 6),
            new Activity(5, 7),
            new Activity(8, 9),
            new Activity(5, 9)
        };

        // sort by finish time
        Arrays.sort(arr, (a, b) -> a.finish - b.finish);

        System.out.println("Selected Activities:");

        int lastFinish = -1;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i].start >= lastFinish) {
                System.out.println("(" + arr[i].start + ", " + arr[i].finish + ")");
                lastFinish = arr[i].finish;
            }
        }
    }
}