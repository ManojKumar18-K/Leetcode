import java.util.*;
class Node{
    int data;
    Node next;
    Node(int data1){
        this.data=data1;
        this.next=null;
    }
}
public class Main{
    public static Node CA2LL(int[] arr){
        Node head=new Node(arr[0]);
        Node mover=head;
        for(int i=1;i<arr.length;i++){
            Node temp=new Node(arr[i]);
            mover.next=temp;
            mover=temp;
        }
        return head;
    }
    public static void main(String[] args){
        int[] arr={2,5,6,7};
        Node head=CA2LL(arr);
        Node temp=head;
        int count=0;
        System.out.println("Elements in linkedList:");
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
            count++;
        }
        System.out.println("Length of LINKEDLIST: "+count);
        //Search Element
        temp=head;
        int val=5;
        while(temp!=null){
            if(temp.data==val){
                System.out.println(val+" Found in linked list");
            }
            temp=temp.next;
        }
    }
}
