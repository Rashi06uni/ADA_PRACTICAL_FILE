import java.util.*;

public class  SubsetSum {

    static int arr[] = {10, 7, 5, 18, 12, 20, 15};
    static int n = arr.length;
    static int target = 35;

    // ---------- BACKTRACKING FUNCTION ----------
    static void subset(int index, int currentSum, ArrayList<Integer> path) {

        // if target achieved
        if (currentSum == target) {
            System.out.println(path);
            return;
        }

        // if sum exceeds or index out of bound
        if (currentSum > target || index == n)
            return;

        // include current element
        path.add(arr[index]);
        subset(index + 1, currentSum + arr[index], path);

        // backtrack (remove element)
        path.remove(path.size() - 1);

        // exclude current element
        subset(index + 1, currentSum, path);
    }

    public static void main(String[] args) {

        System.out.println("Name: RASHI YADAV");
        System.out.println("Roll No: 2401350003\n");

        System.out.println("Subsets with sum " + target + ":");
        subset(0, 0, new ArrayList<>());
    }
}