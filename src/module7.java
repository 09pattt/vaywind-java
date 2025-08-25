public class module7 {
    public int factorial(int num) {
        int index = num;
        int result = 1;
        while (index > 0) {
            result = result * index;
            index--;
        }

        return result;
    }
    public static void main(String[] args) {
        System.out.println("Factorial");
        module7 obj7 = new module7();
        int result = obj7.factorial(8);
        System.out.println("============================");
        System.out.println(8);
        System.out.println(result);
    }
}
