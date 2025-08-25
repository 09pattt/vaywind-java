public class module1 {
    public static int findDigit(int[] nums) {
        int result = 0;
        int counter = 0;
        for (int num : nums) {
            if (num == 1) {
                counter++;
            }
            else {
                counter = 0;
            }
            if (counter > result) {
                result = counter;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        int[] nums = {1,1,0,0,1,1,1,1,0,1,0,2};
        System.out.println(findDigit(nums));
    }
}