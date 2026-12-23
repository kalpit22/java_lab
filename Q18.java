import java.util.Scanner;
public class Q18 {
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
        if(t!=null) {
            t.next=h;
            Node p=t,c=h;
            do {
                Node z=c.next;
                c.next=p;
                p=c;
                c=z;
            }
            while(c!=h);
            h=p;
        }
        if(h!=null)print(h);
    }
}
