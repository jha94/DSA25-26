package Array;

public class AddArr {
    public int[] getConcatenation(int[] nums){
        int[] result = new int[nums.length*2];
        System.arraycopy(nums, 0, result, 0, nums.length);
        System.arraycopy(nums, 0, result, nums.length, nums.length);
        return result;
    }
    public static void main(String[] args) {
        AddArr addArr = new AddArr();
        int[] res = addArr.getConcatenation(new int[]{1,2,3,4});
        for(int num:res){
            System.out.print(num+", ");
        }
    }
}
