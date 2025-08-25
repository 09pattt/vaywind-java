public class module4 {
    public int[] returnRes(int[] arr) { // This method is used to be simple form
        int i = 0;
        int[] result = new int[arr.length];
        for (int n = 0; n < result.length; i++) {
            if (arr[i] == 0) {
                result[n] = 0;
                n++;
                result[n] = 0;
            } else {
                result[n] = arr[i];
            }
            n++;
        }
        return result;
    }
    public void duplicateZeros(int[] arr) { // This method is in the enhanced form.
        int i = 0;
        int[] result = new int[arr.length];
        for (int ii = 0; ii < arr.length; ii++) {
            result[ii] = 1;
        }
        for (int n = 0; n < result.length-1; i++) {
            if (arr[i] == 0) {
                result[n] = 0;
                n++;
                result[n] = 0;
            } else {
                result[n] = arr[i];
            }
            n++;
        }
        if (result[arr.length-1] == 1) {
            result[arr.length-1] = arr[i];
        }
        System.arraycopy(result, 0, arr, 0, arr.length);
        System.out.print("["); // This part is additional part.
        for (int ii = 0; ii < arr.length; ii++) {
            System.out.print(arr[ii]);
            if (ii != arr.length-1) {
                System.out.print(",");
            }
        }
        System.out.print("]");
    }
    public static void main(String[] args) {
        int[] nums = {1,0,3,4,0,4,5,6,8}; //expect {0,0,1,2,0,0,3,4,5,6} as result.
        module4 obj4 = new module4();
        int[] result = obj4.returnRes(nums);
        obj4.duplicateZeros(nums);
        System.out.print("[");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i]);
            if (i != result.length-1) {
                System.out.print(",");
            }
        }
        System.out.print("]");
    }
}
