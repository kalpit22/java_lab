import java.util.Scanner;
public class Q8 {
    static class Node {
        int data;
        Node prev,next;
        Node(int d) {
            data=d;
        }
    }
    static void print(Node h,Node t) {
        Node c=h;
        while(c!=null) {
            System.out.print(c.data+" ");
            c=c.next;
        }
        System.out.println();
        c=t;
        while(c!=null) {
            System.out.print(c.data+" ");
            c=c.prev;
        }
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
                a.prev=t;
                t=a;
            }
        }
        boolean ok=true;
        Node l=h,r=t;
        while(l!=null&&r!=null&&l!=r&&l.prev!=r) {
            if(l.data!=r.data) {
                ok=false;
                break;
            }
            l=l.next;
            r=r.prev;
        }
        System.out.println(ok?"Yes":"No");
    }
}
