import java.util.Scanner;
public class Q20 {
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
        int n=s.nextInt(),k=s.nextInt();
        Node h=null,t=null;
        for(int i=1;i<=n;i++) {
            Node a=new Node(i);
            if(h==null)h=t=a;
            else {
                t.next=a;
                t=a;
            }
        }
        if(t!=null)t.next=h;
        if(h!=null&&k>0) {
            Node p=t,c=h;
            while(c.next!=c) {
                for(int j=1;j<k;j++) {
                    p=c;
                    c=c.next;
                }
                p.next=c.next;
                c=p.next;
            }
            System.out.println(c.data);
        }
    }
}
