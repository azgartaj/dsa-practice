package Arrays;
public class KadaneAlgorithm {
    public static void main(String[] args) {
        int[] arr = new int[] {2, 3, -8, 7, -1, 2, 3};
        System.out.println(getMaxSumSubarray(arr));
    }

    static int getMaxSumSubarray(int[] arr){
        int maxSum = Integer.MIN_VALUE, sumTillHere=0;
        for (int i = 0; i < arr.length; i++) {
            sumTillHere = sumTillHere + arr[i];
            maxSum = Math.max(maxSum, sumTillHere);
            if (sumTillHere < 0) {
                sumTillHere = 0;
            }
        }
        return maxSum;
    }
}
