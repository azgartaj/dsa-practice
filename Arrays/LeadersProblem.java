package Arrays;
import java.util.ArrayList;
import java.util.Collections;

public class LeadersProblem {
    public static void main(String[] args) {
        int[] arr = new int[] { 16, 17, 4, 3, 5, 2 };
        var leaders = getLeaders(arr);
        for (Integer integer : leaders) {
            System.out.println(integer + " ");
        }
    }

    static ArrayList<Integer> getLeaders(int[] arr){
        int maxRight = arr[arr.length - 1];
        ArrayList<Integer> al = new ArrayList<>();
        al.add(maxRight);
        for (int i = arr.length - 2; i >=0; i--) {
            if (maxRight <= arr[i]) {
                maxRight = arr[i];
                al.add(maxRight);
            }
        }
        al.sort(Collections.reverseOrder());
        return al;
    }
}
