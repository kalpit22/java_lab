import java.io.BufferedReader;
import java.io.InputStreamReader;
public class Q11 {
    static class Node {
        String url;
        Node prev, next;
        Node(String url) {
            this.url = url;
        }
    }
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Node current = new Node(br.readLine().trim());
        int q = Integer.parseInt(br.readLine().trim());
        for (int i = 0; i < q; i++) {
            String[] p = br.readLine().trim().split("\\s+");
            if (p[0].equals("visit")) {
                Node a = new Node(p[1]);
                current.next = a;
                a.prev = current;
                current = a;
            }
            else {
                int steps = Integer.parseInt(p[1]);
                while (steps > 0 && (p[0].equals("back") ? current.prev != null : current.next != null)) {
                    current = p[0].equals("back") ? current.prev : current.next;
                    steps--;
                }
                System.out.println(current.url);
            }
        }
    }
}
