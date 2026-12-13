import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String input1 = br.readLine();
        String input2 = br.readLine();
        int target = Integer.parseInt(br.readLine().trim());

        int[] converted = Arrays.stream(input2.split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        int[] counter = new int[201];

        for (int e : converted) {
            counter[e + 100]++;
        }

        System.out.print(counter[target + 100]);

    }
}
