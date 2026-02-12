import java.util.Queue;
import java.util.LinkedList;

public class FirstNonrepeatinLetter {
    public static void solution(String s){
        Queue<Character> q = new LinkedList<Character>();
        int freq[] = new int[26];

        for(int i = 0; i < s.length(); i++){
            char curr = s.charAt(i);
            q.add(curr);
            freq[curr-'a']++;
            while(!q.isEmpty() && freq[q.peek()-'a'] > 1){
                q.remove();
            }
            if(q.isEmpty()){
                System.out.println("-1");
            }else{
                System.out.println(q.peek());
            }
           

        }
    }
    public static void main(String args[]){
        String s = "aabccxb";
        solution(s);
    }
}
