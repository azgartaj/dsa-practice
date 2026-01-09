package Arrays;
import java.util.HashMap;

public class VotingProblem {
    public static void main(String[] args) {
        int[] arr = new int[] {1, 1, 2, 1, 3, 5, 1};
        System.out.println(mooreVoting(arr));
    }

    static int majorityElement(int[] arr) {
        HashMap<Integer, Integer> hm = new HashMap<>();

        for (int i : arr) {
            if (!hm.containsKey(i)) {
                hm.put(i, 0);
            }
            hm.put(i, hm.get(i) + 1);
            if (hm.get(i) > arr.length / 2) {
                return i;
            }
        }
        return -1;
    }

    static int mooreVoting(int[] arr) {
        int candidate = 0, count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (count == 0) {
                candidate = arr[i];
                count++;
                continue;
            }
            if (candidate == arr[i]) {
                count++;
            } else {
                count--;
            }
        }

        count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (candidate == arr[i]) {
                count++;
            }
        }
        if (count > arr.length / 2) {
            return candidate;
        }
        return -1;
    }
}
