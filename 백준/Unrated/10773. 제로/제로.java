import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int inputTotal = Integer.parseInt(br.readLine());

        Deque<Integer> dq = new ArrayDeque<>();

        for (int i=0; i<inputTotal; i++) {
            int num = Integer.parseInt(br.readLine());
            if (num == 0 && !dq.isEmpty()) {
                dq.pop();
            } else {
                dq.push(num);
            }
        }

        int answer = 0;
        for (int num : dq) {
            answer += num;
        }
        System.out.println(answer);
    }
}
