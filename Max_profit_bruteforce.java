public class Max_profit_bruteforce {
    public static void main(String[] args) {
        int[] arr={-5, 2, 3, -1, 4, -8, 6};
        int start=0;
        int end=0;
        int maxsum=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum+=arr[j];
                if(sum>maxsum){
                    maxsum=sum;
                    start=i;
                    end=j;
                }
            }
        }
        System.out.println("max profit :"+maxsum);
        for(int i=start;i<=end;i++){
            System.err.print(arr[i]);
            if(i<end){
                System.out.print(",");
            }
        }
    }
    
}
