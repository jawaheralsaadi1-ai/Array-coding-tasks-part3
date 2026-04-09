
public class Main {
    static void main(String[] args) {
        //Task 16
        int[] Arraytest16 = {1, 4, 1, 4};
        System.out.println("Task 16 : Result : " + only14(Arraytest16));
    }

    //Task 16 Method
    public static boolean only14(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 4 && nums[i] != 1) return false;

        }
        return true;
    }
}