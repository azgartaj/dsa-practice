package Sorting;
public class QuickSort {
    public static void main(String[] args) {
        int[] arr = new int[]{9,5,4,2,1,6,3,7,8};
        quickSort(arr, 0, arr.length - 1);

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    static void quickSort(int[] arr, int start, int end){
        if (start >= end)
            return;
        int pivot = arr[end];
        int anchor = start;
        for (int i = start; i < end; i++){
            if (arr[i] > pivot){
                swap(arr, anchor, i);
                anchor++;
            }
        }
        swap(arr, anchor, end);

        quickSort(arr, start, anchor - 1);
        quickSort(arr, anchor + 1, end);
    }

    static void swap(int[] arr, int pos1, int pos2) {
        int x = arr[pos1];
        arr[pos1] = arr[pos2];
        arr[pos2] = x;
    }
}
