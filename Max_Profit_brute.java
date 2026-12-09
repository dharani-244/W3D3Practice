import java.sql.Time;

public class Max_Profit_brute {
    
public static void main(String[] args) {
    int[] arr={7,2,5,1,8,3,9};
    int max=0;
    int buy=0;
    int sell=0;
    for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr.length;j++){
            int profit=arr[i]-arr[j];
            if(profit>max){
                max=profit;
                buy=arr[j];
                sell=arr[i];
            }
        }
    }
    System.err.println("Maximum profit :"+max);
    System.out.println("buy price :"+buy);
    System.out.println("sell price :"+sell);
}
}
