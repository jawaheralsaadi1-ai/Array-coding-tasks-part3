
public class Main {
    static void main(String[] args) {
        //Task 16
        int[] Arraytest16 = {1, 4, 1, 4};
        System.out.println("Task 16 : Result : " + only14(Arraytest16));
        //Task 17
        int[] Arraytest17 = {1, 2, 1, 4};
        System.out.println("Task 17 : Result : " + isEverywhere(Arraytest17,4));
    }

    //Task 16 Method
    public static boolean only14(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 4 && nums[i] != 1) return false;

        }
        return true;
    }
    //Task 17 method
    public static boolean isEverywhere (int [] nums, int val){
        for(int i = 0; i < nums.length - 1; i++){
            if(nums[i] != val && nums[i+1] != val) return false;
        }
    return true;
}}

