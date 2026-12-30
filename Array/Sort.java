package Array;

public class Sort {
    int[] sortedArray(int[] nums){
        for(int i = 0; i < nums.length - 1; i++){
            int smallestIndex = i;
            for(int j=i+1;j<nums.length;j++){
                if(nums[smallestIndex]>nums[j]){
                    smallestIndex = j;
                }
            }
            int temp = nums[i];
            nums[i] = nums[smallestIndex];
            nums[smallestIndex] = temp;
        }
        return nums;
    }

    public static void main(String[] args) {
        Sort sort = new Sort();
        int[] result = sort.sortedArray(new int[]{10, 2, 4});
        for(int num : result){
            System.out.println(num);
        }
    }
}
