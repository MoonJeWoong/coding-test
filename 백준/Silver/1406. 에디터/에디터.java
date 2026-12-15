import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.ListIterator;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char[] inputs = br.readLine().toCharArray();
        LinkedList<Character> contents = new LinkedList<>();
        for (char c : inputs) {
            contents.add(c);
        }
        ListIterator<Character> it = contents.listIterator(contents.size());

        int count = Integer.parseInt(br.readLine());
        for (int i=0; i<count; i++) {
            String[] inputs2 = br.readLine().split(" ");

            if (inputs2[0].equals("P")) {
                it.add(inputs2[1].charAt(0));
            } else if (inputs2[0].equals("L") && it.hasPrevious()) {
                it.previous();
            } else if (inputs2[0].equals("D") && it.hasNext()) {
                it.next();
            } else if (inputs2[0].equals("B") && it.hasPrevious()) {
                it.previous();
                it.remove();
            }
        }

        StringBuilder sb = new StringBuilder();
        for (char c : contents) {
            sb.append(c);
        }
        System.out.println(sb);
    }
}
