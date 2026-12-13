import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] answers = new int[n];

        for (int i=0; i<n; i++) {
            String[] inputs = br.readLine().split(" ");
            char[] input1 = inputs[0].toCharArray();
            char[] input2 = inputs[1].toCharArray();

            int[] counter1 = new int[26];
            int[] counter2 = new int[26];

            for (char c : input1) {
                counter1[c - 'a']++;
            }

            for (char c : input2) {
                counter2[c - 'a']++;
            }

            if (Arrays.equals(counter1, counter2)) {
                answers[i] = 1;
            }
        }

        for (int ans : answers) {
            if (ans == 1) {
                System.out.println("Possible");
            } else {
                System.out.println("Impossible");
            }
        }
    }
}
