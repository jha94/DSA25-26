package Array;

public class AddArr {
    public int[] getConcatenation(int[] nums){
        int[] res = new int[nums.length*2];
        System.arraycopy(nums, 0, res, 0, nums.length);
        System.arraycopy(nums, 0, res, nums.length, nums.length);
        return res;
    }
    public static void main(String[] args) {
        AddArr addArr = new AddArr();
        int[] res = addArr.getConcatenation(new int[]{1,2,3,4});
        for(int num:res){
            System.out.println(num);
        }
    }
}
