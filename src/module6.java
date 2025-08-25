public class module6 {
    public int removeElement(int[] nums, int val) {
        System.out.println(nums[val]);
        int p = 0;
        int k = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == val) {
                k++;
            } else {
                nums[i] = nums[p];
            }
            p++;
        }
        return k;
    }
    public static void main(String[] args) {
        int[] nums = {0,1,2,2,3,0,4,2};
        int val = 2;
        module6 obj6 = new module6();
        int k = obj6.removeElement(nums, val);
        System.out.print(k);
    }
}
