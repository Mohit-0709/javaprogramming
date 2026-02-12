import java.util.*;
public class StockSpan {
public static void span(int stocks[] , int [] span){
    
    Stack<Integer> s = new Stack<>();//this will track the indexes
    s.push(0);
    span[0] =1;
    for(int i =1 ; i<stocks.length ; i++){
        int currPrice = stocks[i];
        while(!s.isEmpty() && currPrice>=stocks[s.peek()]){
            s.pop();
        }
        if(s.isEmpty()){
            span[i] = i+1;
        }else{
            int prevHigh = s.peek();
            span[i] = i-prevHigh;
        }
        s.push(i);
    }
   
}
public static void main(String args[]){
    int stocks[] = {100 , 80 , 60 ,70 , 60 , 85 , 100};
    int span [] = new int[7];
   span(stocks , span);
   for(int i =0 ; i<span.length ; i++){
    System.out.print(span[i]+" ");
   }
}
}
