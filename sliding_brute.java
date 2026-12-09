public class sliding_brute {
    
    public static void main(String[] args) {

        int[] arr = {10, 20, 15, 30, 25, 40, 35};
        int k = 3;

        System.out.print("[");

        for (int i = 0; i <= arr.length - k; i++) {

            int max = arr[i];

            for (int j = i; j < i + k; j++) {
                if (arr[j] > max) {
                    max = arr[j];
                }
            }

            System.out.print(max);

            if (i < arr.length - k) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }

    
}
