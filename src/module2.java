public class module2 {
    public static int findDigit(int[] nums) {
        int result = 0;
        for (int num: nums) {
            int i = 0;
            while (num > 0) {
                num = num / 10;
                i++;
            }
            if (i % 2 == 0) {
                result++;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        int[] nums = {555,20,678,1771,12345,7,889900}; //expect 3 from this input
        System.out.println(findDigit(nums));
    }
}