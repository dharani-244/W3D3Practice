public class SecondHighestSalaryBruteForce {
     public static void main(String[] args) {
         int[] salaries = {45000, 65000, 35000, 90000, 65000, 80000};

        int n = salaries.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (salaries[j] > salaries[j + 1]) {
                    int temp = salaries[j];
                    salaries[j] = salaries[j + 1];
                    salaries[j + 1] = temp;
                }
            }
        }

        int highest = salaries[n - 1];
        int secondHighest = -1;

        for (int i = n - 2; i >= 0; i--) {
            if (salaries[i] != highest) {
                secondHighest = salaries[i];
                break;
            }
        }

        System.out.println("Second Highest Salary: " + secondHighest);
    }
     
}
    

