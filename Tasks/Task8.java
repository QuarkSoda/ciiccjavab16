package Tasks;

public class Task8 {
    public static void main(String[] args) {
        int sum = cumulativeSum(1, 2, 3, 4, 5);
        System.out.println("Cumulative Sum: " + sum);

    }

    public static int cumulativeSum(int... nums) {
        int overallTotal = 0;

        for (int num : nums) {
            overallTotal += num;
        }

        return overallTotal;
    }
}