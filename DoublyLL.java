public class DoublyLL {
    public class Node{
        int data;
        Node next;
        Node prev;
        public Node(int data){
            this.data = data;
            this.next = null;
            this.prev =null;
        }
       

    }
        public static Node head;
        public static Node tail;
        public static int size;
    public void addFirst(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null){
             head =tail =  newNode;
             return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;

    }
    public int removeFirst(){
        if(head==null){
            System.out.println("link list is empty");
            return Integer.MIN_VALUE;
        }else if(head.next == null){
            int deleted = head.data;
            head=tail=null;
            size--;
            return deleted;
        }
        int deleted = head.data;
        head = head.next;
        head.prev=null;
       
        size--;
        return deleted;

    }
    public void print(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+"<->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void reverse(){
        Node previous = null;
        Node curr = head;
        Node next;
        while(curr!=null){
            next = curr.next;
            curr.next = previous;
            curr.prev = next;
            previous= curr;
            curr = next;
        }
        head = previous;
    }
    public static void main(String args[]){
      DoublyLL dll = new DoublyLL();
      dll.addFirst(1);
      dll.addFirst(2);
      dll.addFirst(3);
      dll.print();
    //   dll.removeFirst();
      dll.reverse();
      dll.print();

    }
}
