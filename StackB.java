import java.util.*;
public class StackB{
    public static class Node{//this is the stack using link list
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }

    }
    public static class Stack{

        //Stack using ArrayList
        // static ArrayList<Integer> list = new ArrayList<>();
        // public static boolean isEmpty(){
        //     return list.size()==0;
        // }

        // public static void push(int data){
        //     list.add(data);
        // }

        // public static int pop(){
        //     if(isEmpty()){
        //         return -1;
        //     }
        //     int top = list.get(list.size()-1);
        //     list.remove(list.size()-1);
        //     return top;
        // }

        // public static int peek(){
        //     if(isEmpty()){
        //         return -1;
        //     }
        //     return list.get(list.size()-1);
        // }

        // Stack Using Link List

        static Node head = null;
        public boolean isEmpty(){
            return head==null;
        }

        public void push(int data){
            Node newNode = new Node (data);
            if(isEmpty()){
                  head = newNode;
                  return;
            }
            newNode.next = head;
            head = newNode;
        }

        public int pop(){
            if(isEmpty()){
                System.out.println("stack is empty");
                return -1;
            }else if(head.next == null){
                int val = head.data;
                head = null;
                return val;
            }
            int val = head.data;
            head = head.next;
            return val;
        }

        public int peek(){
            if(isEmpty()){
                return -1;
            }
            return head.data;
        }

    
    }
    public static void main(String args[]){
         Stack s = new Stack();
         s.push(1);
         s.push(2);
         s.push(3);
         while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
         }
    }
}