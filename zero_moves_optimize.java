import java.util.Arrays;

public class zero_moves_optimize {
    public static void main(String[] args) {
        int[] arr={0, 15, 0, 25, 40, 0, 10};
        int position=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                arr[position++]=arr[i];
            }
           
        }
        while (position < arr.length) {
            arr[position++] = 0;
        }
         System.out.println(Arrays.toString(arr));
    }
    
}
