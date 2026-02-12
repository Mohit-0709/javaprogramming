public class LinkedList{
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    static int size;

    public void addFirst(int data){
        //creating new node
        Node newNode = new Node(data);
        size++;
        if(head==null){
            head = tail = newNode;
            return;
        }
        //step 2 
        newNode.next = head;
        //step3 
        head = newNode; 

    }

    public void addLast(int data){
        Node newNode = new Node(data);
        size++;
        if(head==null){
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }
    
    public void addMiddle(int idx , int data){
        if(idx==0){
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        int i=0;
        Node temp = head;
        while(i<idx-1){
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }
    
    public void insertrec(int data , int idx){
        head = insertrec(data , idx , head);
    }
    public Node insertrec(int data , int idx , Node node){
          if(idx==0){
            Node temp = new Node(data);
            temp.next = node;
            size++;
            return temp;
          }
          node.next = insertrec(data , idx-1 , node.next);
          return node;
    }


    public void print(){
        if(head==null){
            System.out.println("Link List is empty");
        }
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp= temp.next;
        }System.out.println("null");
    }

    public int removeFirst(){
        if(head==null){
            System.out.println("nothing to delete");
            return Integer.MIN_VALUE;
        }else if(size==1){
            int value = head.data;
            head = tail = null;
            size=0;
            return value;
        }
            int val = head.data;
            head = head.next;
            size--;
            return val;
        
    }

    public int removeLast(){
        if(head==null){
            System.out.println("link list is empty");
            return Integer.MIN_VALUE;
        }else if(size==1){
            int val = head.data;
            head = tail = null;
            size=0;
            return val;
        }
        //traversing till the second last node to deletelast node
        Node prev = head;
        for(int i=0 ;i<size-2 ; i++){
            prev = prev.next;
        }
        int val = prev.next.data;
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }

    public int recursiveSearch(Node head , int target , int i ){
        if(head==null){
            return -1;
        }
        if(head.data==target){
            return i;
        }
        return recursiveSearch(head.next , target , i+1);
    }

    public void reverse(){
        Node prev = null;
        Node curr = tail = head;
        Node next;
        while(curr!=null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    public void deleteNthFromLast(int n){
        int sz = 0;
        Node temp = head;
        while(temp!=null){
            sz++;
            temp = temp.next;
        }
        if(n==size){
            head= head.next;
            return;
        }
        int i=1;
        int iToFind = sz-n;
        Node prev = head;
        while(i<iToFind){
            prev = prev.next;
            i++;

        }
        prev.next = prev.next.next;
        
    }

    public Node findMid(Node head){
        Node slow = head;
        Node fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public boolean isPalidrome(){
        if(head==null || head.next==null){
            return true;
        }

        //step 1 is to find middle node
        Node midNode = findMid(head);
        //step 2 is to reverse the second half only after the mid 
         Node prev = null;
         Node curr = midNode;
         Node next;
         while(curr!=null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;

         }
         Node left = head;
         Node right = prev;  //right half head

         //step 3 is to compare left half and right half
         while( right!=null){
            if(left.data!=right.data){
                return false;
            }
            left = left.next;
            right = right.next;
         }
         return true;
    }

    public static boolean isCycle(){
        Node slow=head;
        Node fast = head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return true;//cycle exist
            }
        }
        return false;
    }

    public static void removeCycle(){
        Node slow= head;
        Node fast = head;
        boolean cycle = false;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast = fast.next.next;
            if(slow==fast){
                cycle = true;
                break;
            }

        }
        if(cycle==false){
            System.out.println("cycle not present");
            return;
        }
        
        Node prev = head;  //for storing last node
        slow=head;
        while(slow!=fast){
            slow = slow.next;
            prev = fast;
            fast = fast.next;
        }
        prev.next = null;
    }

    //Merge Sort For Link List

    public Node getMid(Node head){
        Node slow = head;
        Node fast = head.next;
        while(fast!=null && fast.next!=null){
            slow= slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public Node merge(Node h1 , Node h2){
        Node mergeLL = new Node(-1);
        Node temp = mergeLL;

        while(h1!=null && h2!= null){
            if(h1.data <= h2.data){
                 temp.next =h1;
                 h1 = h1.next;
                 temp = temp.next;

            }else{
                temp.next = h2;
                h2 = h2.next;
                temp = temp.next;
            }
        }
        while(h1!=null){
            temp.next =h1;
                 h1 = h1.next;
                 temp = temp.next;
        }
        while(h2!=null){
            temp.next = h2;
                h2 = h2.next;
                temp = temp.next;
        }
        return mergeLL.next;
    }
    public Node mergeSort(Node head){
        // base case
        if(head==null || head.next==null){
            return head;
        }

        //find mid 
        Node mid = getMid(head);

        //call mergeSort for left and right half
        Node rightH = mid.next;
        mid.next =null;
        Node newLeft = mergeSort(head);
       Node newRight =  mergeSort(rightH);

        //call the merge 
        return merge(newLeft , newRight);

    }

    public void zigzag(){
        //step 1  is to find mid
        Node slow = head;
        Node fast = head.next;
        while(fast!=null && fast.next!=null){
            slow= slow.next;
            fast = fast.next.next;
        }
         Node mid = slow;

         //step 2 is to reverse the second half after the mid
         Node curr = mid.next;
         mid.next = null;
         Node prev = null;
         
         Node next;
         while(curr!=null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
         }

         Node left = head;
         Node rightH = prev;
         Node nextL , nextR;
         //step 3 is alternate merging
         while(left!=null && rightH!=null){
            nextL = left.next;
            left.next = rightH;
            nextR = rightH.next;
            rightH.next = nextL;

            left = nextL;
            rightH = nextR;
         }

    }
    public static void main(String args[]){
        LinkedList ll = new LinkedList();
        // ll.head = new Node(1);

        // ll.addFirst(2);
        // ll.addFirst(1);
        // ll.addLast(3);
        // ll.addLast(4);
        // ll.addMiddle(2,7);
        // // ll.print();
        // // // ll.removeFirst();
        // // ll.removeLast();
        // ll.print();
        // // ll.reverse();
        // ll.deleteNthFromLast(3);
        // ll.print();
        // // System.out.println(ll.recursiveSearch(head , 5 , 0));
        // // System.out.println(size);

        // ll.addLast(1);
        // ll.addLast(2);
        // ll.addLast(3);
        // ll.addLast(2);
        // ll.addLast(1);
        // ll.print();
        // System.out.println(ll.isPalidrome());

        // head = new Node(1);
        // head.next = new Node(2);
        // head.next.next = new Node(3);
        // head.next.next.next = head;  //1->2->3->1 cyclic
        // System.out.println(isCycle());
        // removeCycle();
        // System.out.println(isCycle());

    //     ll.addFirst(1);
    //     ll.addFirst(2);
    //     ll.addFirst(3);
    //     ll.addFirst(4);
    //     ll.addFirst(5);
    //     ll.print();
    // //    ll.head =  ll.mergeSort(ll.head);

    // ll.zigzag();
    //     ll.print();


         ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(3);
        ll.addFirst(4);
        ll.addFirst(5);
        ll.print();
        ll.insertrec(10 , 3 );
        ll.print();

         
    }
}
