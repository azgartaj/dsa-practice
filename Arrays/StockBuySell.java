package Arrays;
public class StockBuySell {
    public static void main(String[] args) {
        int[] arr = new int[] {10, 20, 20, 25};
        System.out.println(maxProfit(arr));
    }

    static int maxProfit(int[] arr) {
        int lastMin = Integer.MAX_VALUE, maxProfit = 0;
        lastMin = arr[0];
        for (int i = 1; i < arr.length - 1; i++) {
            // V
            if (arr[i - 1] > arr[i] && arr[i] <= arr[i + 1]) {
                lastMin = arr[i];
            }
            // ^ 
            else if (arr[i - 1] < arr[i] && arr[i] >= arr[i + 1]) {
                maxProfit += arr[i] - lastMin;
                lastMin = arr[i];
            } 
            if (i == arr.length - 2 && arr[i] < arr[i + 1]){
                maxProfit += arr[i + 1] - lastMin;
            }
        }
        return maxProfit;
    }
}
