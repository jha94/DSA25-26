package Array;

public class Sort {
    int[] sortedArray(int[] nums){
        for(int index=0;index<nums.length;index++){
            int smallestIndex = index;
            for(int ind=index+1;ind<nums.length;ind++){
                if(nums[ind]<nums[smallestIndex]){
                    smallestIndex = ind;
                }
            }
            int temp = nums[index];
            nums[index] = nums[smallestIndex];
            nums[smallestIndex] = temp;
        }
        return nums;
    }
    public static void main(String[] args) {
        Sort sort = new Sort();
        int[] result = sort.sortedArray(new int[]{10, 2, 4,1, 3});
        for(int num : result){
            System.out.println(num);
        }
    }
}
