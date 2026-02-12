public class BestTimeStock {
    public static int maxProfit(int[] prices) {
        
        int maxProfit =0;
        int Buy = Integer.MAX_VALUE ;
        for(int i =0 ; i<prices.length ; i++){
             if(Buy<prices[i]){
                int profit =  prices[i] -Buy;
                maxProfit=Math.max(profit , maxProfit);
             }else{
                Buy = prices[i];
             } 

        }
        return maxProfit;
    }
   public static void main(String args[]){
    int arr[] = {7,1,5,3,6,4};
    System.out.print(maxProfit(arr));
   }

}
