import java.util.*;
public class ValidParanthesis {
    public static boolean isValid(String s){
        Stack<Character> c = new Stack<>();
        for(int i =0 ; i<s.length() ; i++){
            char curr = s.charAt(i);
            if(curr=='(' || curr=='{'  || curr=='['){
                c.push(curr);
            }else{
                if(c.isEmpty()){
                    return false;
                }else
                if((curr==')'&&c.peek()=='(')|| (curr=='}'&&c.peek()=='{') || (curr==']' && c.peek()=='[')){
                    c.pop();
                }else{
                    return false;
                }
            }
        }
        if(!c.isEmpty()){
            return false;
        }
        return true;
    }
    public static boolean isDuplicate(String s){
        Stack<Character> c = new Stack<>();
        for(int i =0 ; i<s.length() ; i++){
            char curr = s.charAt(i);
            if(curr==')'){
                 int count=0;
                 while(c.peek()!='('){
                    c.pop();
                    count++;
                 }if(count<1){
                    return true; //duplicate exist
                 }else{
                    c.pop(); // opening bracket
                 }
            }else{
                c.push(curr);
            }

        }
        return false;
    }
    public static void main(String args[]){
        // String s = "))))))))))";
        // System.out.println(isValid(s));

        String s = "(((a)+(b)))";
        System.out.println(isDuplicate(s));
    }
}
