
public class LinkedList {
    Node head;
    static class Node
    {
        int data;
        Node next;
        // constructor
        Node(int d)
        {
            this.data=d;
        }
    }


    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list = insert(list,5);
        list = insert(list,10);
        list =insert(list,15);
        list = insert(list,20);
        list =insert(list,25);
        list =insert(list,35);
        list =insert(list,45);
        list=insertfirst(list,2);
        list=insertfirst(list,5);
        printLinkedList(list);
    }
    private static LinkedList  insertfirst(LinkedList list,int i){
        Node newNode = new Node(i);
        newNode.next=null;
        if(list.head==null)
        list.head=newNode;
        newNode.next=list.head;
        list.head=newNode;
        return list;

    }

    private static void printLinkedList(LinkedList list) {
                Node temp = list.head;
                while(temp!=null) {
                    System.out.print(temp.data+"->"+" ");
                    temp=temp.next;
                }
    }

    private static LinkedList insert(LinkedList list, int i) {
            Node newNode = new Node(i);
            newNode.next=null;
            if(list.head==null)
            {
                list.head=newNode;
            }
            else {
                Node temp=list.head;
                while(temp.next!=null)
                        temp=temp.next;
                temp.next=newNode;
            }

        return list;
    }


}