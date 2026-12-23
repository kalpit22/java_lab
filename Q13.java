import java.util.Scanner;
public class Q13 {
    static class Node {
        int data;
        Node next;
        Node(int d) {
            data=d;
        }
    }
    static void print(Node h) {
        Node c=h;
        do {
            System.out.print(c.data+" ");
            c=c.next;
        }
        while(c!=h);
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        Node h=null,t=null;
        for(int i=0;i<n;i++) {
            Node a=new Node(s.nextInt());
            if(h==null)h=t=a;
            else {
                t.next=a;
                t=a;
            }
        }
        int x=s.nextInt();
        if(x==1&&t!=null)t.next=h;
        boolean ok=false;
        if(h!=null) {
            Node c=h.next;
            while(c!=null&&c!=h)c=c.next;
            ok=c==h;
        }
        System.out.println(ok?"Yes":"No");
    }
}
