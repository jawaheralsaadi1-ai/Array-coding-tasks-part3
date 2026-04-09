
public class Main {
    static void main(String[] args) {
        //Task 16
        int[] Arraytest16 = {1, 4, 1, 4};
        System.out.println("Task 16 : Result : " + only14(Arraytest16));
        //Task 17
        int[] Arraytest17 = {1, 2, 1, 4};
        System.out.println("Task 17 : Result : " + isEverywhere(Arraytest17, 4));
        //Task 18
        int[] Arraytest18 = {7, 7,6, 8, 6};
        System.out.println("Task 18 : Result : " + has77(Arraytest18));
        //Task 19
        int[] Arraytest19 = {3, 7, 2, 1, 3};
        System.out.println("Task 19 : Result : " + haveThree(Arraytest19));
    }

    //Task 16 Method
    public static boolean only14(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 4 && nums[i] != 1) return false;

        }
        return true;
    }


    //Task 17 method
    public static boolean isEverywhere(int[] nums, int val) {
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] != val && nums[i + 1] != val) return false;
        }
        return true;
    }

    //Task 18 Method
    public static boolean has77(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == 7 && nums[i + 1] == 7) return true;
            if (i < nums.length - 2 && nums[i] == 7 && nums[i + 2] == 7) return true;
        }
        return false;
    }
    //Task 19 Method
    public static boolean haveThree (int[] nums) {
        int count3 = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == 3) {
                count3++;}
            if(i < nums.length - 1 && nums[i] == 3 && nums[i+1] == 3) return false;
        }
        return count3 == 3;
    }
}

