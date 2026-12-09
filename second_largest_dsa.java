import java.util.Scanner;

public class second_largest_dsa {
        public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int largest=Integer.MIN_VALUE;
        int second_l=Integer.MIN_VALUE;         //sc=O(1)  tc=O(n)

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]>largest){
                second_l=largest;
                largest=arr[i];
            }else if(arr[i]>second_l && arr[i]<largest){
                second_l=arr[i];
            }
        }
        System.out.println("largest :"+second_l);
        
    }
    
}
