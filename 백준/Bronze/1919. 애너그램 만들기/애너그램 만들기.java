import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char[] inputs1 = br.readLine().toCharArray();
        char[] inputs2 = br.readLine().toCharArray();

        int[] counter1 = new int[26];
        int[] counter2 = new int[26];

        for (char c : inputs1) {
            counter1[c - 'a']++;
        }

        for (char c : inputs2) {
            counter2[c - 'a']++;
        }

        int answer = 0;
        for (int i=0; i<26; i++) {
            answer += Math.abs(counter1[i] - counter2[i]);
        }

        System.out.print(answer);
    }
}
