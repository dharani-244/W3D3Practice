public class Missing_optimize {
    public static void main(String[] args) {
        int[] arr={1, 2, 3, 5, 6, 7};
        int n=7;
        int e=n*(n+1)/2;
        int sum=0;
        for(int num:arr){
            sum+=num;
        }
        int m=e-sum;
        System.out.println("missing :"+m);
    }
    
}
