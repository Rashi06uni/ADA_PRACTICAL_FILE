

public class RABINKARP {

    static final int d = 256; // number of characters

    public static void rabinKarp(String text, String pattern, int q) {

        int n = text.length();
        int m = pattern.length();

        int p = 0; // hash value for pattern
        int t = 0; // hash value for text
        int h = 1;

        // calculate h = pow(d, m-1) % q
        for (int i = 0; i < m - 1; i++)
            h = (h * d) % q;

        // initial hash values
        for (int i = 0; i < m; i++) {
            p = (d * p + pattern.charAt(i)) % q;
            t = (d * t + text.charAt(i)) % q;
        }

        // ---------- SEARCH ----------
        for (int i = 0; i <= n - m; i++) {

            // check hash
            if (p == t) {
                int j;
                for (j = 0; j < m; j++) {
                    if (text.charAt(i + j) != pattern.charAt(j))
                        break;
                }

                if (j == m)
                    System.out.println("Pattern found at index " + i);
            }

            // calculate next window hash
            if (i < n - m) {
                t = (d * (t - text.charAt(i) * h)
                        + text.charAt(i + m)) % q;

                if (t < 0)
                    t = t + q;
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("Name: RASHI YADAV");
        System.out.println("Roll No: 2401350003\n");

        String text = "AABAACAADAABAABA";
        String pattern = "AABA";

        rabinKarp(text, pattern, 101); // 101 = prime number
    }
}