import java.util.*;
public class ChocolaGreedy {
    public static void main(String args[]){
        int n=4 ; 
        int m=6;
        Integer []costVer = {2,1,3,1,4};
        Integer []costHor = {4,1,2};

        Arrays.sort(costVer , Collections.reverseOrder());
        Arrays.sort(costHor , Collections.reverseOrder());

        int hc =0 ; int vc =0; //konsa cut lagne wala h 
        int hp =1 ; int vp = 1; //total pieces
        int cost =0;

        while(hc <costHor.length && vc <costVer.length){
             if(costVer[vc]<=costHor[hc]){  //horizontal cut
                  cost = cost+(vp*costHor[hc]);
                  hc++;
                  hp+=1;
             }else{
                cost = cost+(hp*costVer[vc]);
                vc++;
                vp+=1;
             }
        }

        while(hc <costHor.length){
             cost = cost+(hp*costHor[hc]);
                  hc++;
                  vp+=1;
        }

        while(vc <costVer.length){
            cost = cost+(vp*costVer[vc]);
                vc++;
                hp+=1;
        }

        System.out.print("Minimum cost of cuts :" + cost);
    }
}
