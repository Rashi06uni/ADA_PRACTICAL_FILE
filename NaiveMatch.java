
public class NaiveMatch {

    public static void main(String[] args) {

        System.out.println("Name: RASHI YADAV");
        System.out.println("Roll No: 2401350003\n");

        String text = "AABAACAADAABAABA";
        String pattern = "AABA";

        int n = text.length();
        int m = pattern.length();

        System.out.println("Pattern found at indices:");

        for (int i = 0; i <= n - m; i++) {

            int j;

            for (j = 0; j < m; j++) {
                if (text.charAt(i + j) != pattern.charAt(j))
                    break;
            }

            if (j == m)
                System.out.println(i);
        }
    }
}