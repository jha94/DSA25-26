package array;

public class AddArr {
    public int[] getConcatenated(int[] nums){
        int[] result = new int[2*nums.length];
        System.arraycopy(nums, 0, result, 0, nums.length);
        System.arraycopy(nums, 0, result, nums.length, nums.length);
        return result;
    }
    
    public static void main(String[] args){
        AddArr addArr = new AddArr();
        int[] result = addArr.getConcatenated(new int[]{1, 2, 3, 4});
        for(int num:result){
            System.out.println(num);
        }
    }
}
