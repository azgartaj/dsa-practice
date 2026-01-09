package Arrays;
public class ProductExceptSelf {
    public static void main(String[] args) {
        int[] arr = new int[] {-1,1,0,-3,3};
        var prodArr = getProductArray(arr);

        for (int i : prodArr) {
            System.out.print(i + " ");
        }
    }

    static int[] getProductArray(int[] arr) {
        int allProduct = 1;
        int zerosFound = 0;

        int[] productArr = new int[arr.length];

        for (int i : arr) {
            if (i == 0) {
                zerosFound++;
            } else {
                allProduct *= i;
            }
        }

        if (zerosFound > 1) {
            for (int i = 0; i < productArr.length; i++) {
                productArr[i] = 0;
            }
            return productArr;
        } 

        for (int i = 0; i < productArr.length; i++) {
            if (zerosFound == 1) {
                if (arr[i] == 0) {
                    productArr[i] = allProduct;
                }
                else {
                    productArr[i] = 0;
                }
            } else {
                productArr[i] = allProduct / arr[i];
            }
        }
        return productArr;
    }
}
