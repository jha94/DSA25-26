package array;

public class AddArr {
    public int[] result(int[] nums){
        int[] resultArr = new int[2*nums.length];
        System.arraycopy(nums, 0, resultArr, 0, nums.length);
        System.arraycopy(nums, 0, resultArr, nums.length, nums.length);
        return resultArr;
    }
    public static void main(String[] args) {
        AddArr add = new AddArr();
        int[] result = add.result(new int[]{1, 2, 3, 4, 5});
        for(int num:result){
            System.out.println(num);
        }
    }
}
