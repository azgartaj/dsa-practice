package Sorting;
public class MergeSort {
    public static void main(String[] args) {
        int[] arr = new int[]{9,5,4,2,1,6,3,7,8};
        mergeSort(arr, 0, arr.length - 1);

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    static void mergeSort(int[] arr, int start, int end){
        if (start >= end)
            return;
        int mid = (start + end) / 2;
        mergeSort(arr, start, mid);
        mergeSort(arr, mid + 1, end);
        mergeArrs(arr, start, end);
    }

    static void mergeArrs(int[] arr, int start, int end){
        if (start >= end) {
            return;
        }
        int[] mergedArr = new int[end - start + 1];
        int mid = (start + end) / 2;
        int i = 0, pos1 = start, pos2 = mid + 1;
        while(pos1 <= mid && pos2 <=end) {
            if (arr[pos1] < arr[pos2]){
                mergedArr[i] = arr[pos1];
                pos1++;
            } else {
                mergedArr[i] = arr[pos2];
                pos2++;
            }
            i++;
        }

        while (pos1 <= mid) {
            mergedArr[i] = arr[pos1];
            i++; pos1++;
        }

        while (pos2 <= end) {
            mergedArr[i] = arr[pos2];
            i++; pos2++;
        }

        for (i = 0; i < mergedArr.length; i++){
            arr[start + i] = mergedArr[i];
        }
    }
}
