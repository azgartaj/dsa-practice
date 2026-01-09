package Sorting;
public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9};
        System.out.println(getPos(1, arr));
        System.out.println(getPos(9, arr));
        System.out.println(getPos(5, arr));
        System.out.println(getPos(3, arr));
        System.out.println(getPos(7, arr));
        System.out.println(getPos(0, arr));
    }

    static int getPos(int number, int[] arr){
        return getPosInternal(number, arr, 0, arr.length - 1) + 1;
    }

    static int getPosInternal(int num, int[] arr, int start, int end){
        if (start > end) {
            return -1;
        }
        int mid = (start + end)/2;
        if (arr[mid] == num){
            return mid;
        } else if (arr[mid] > num){
            return getPosInternal(num, arr, start, end - 1);
        } else {
            return getPosInternal(num, arr, start + 1, end);
        }
    }
}
