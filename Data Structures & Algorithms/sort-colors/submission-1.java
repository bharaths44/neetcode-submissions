class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        int[] counts = new int[3];

        for (int i= 0; i< n ; i++){
            counts[nums[i]]++;
        }

        int i=0;
        for(int num=0; num<3; num++){
            for(int j=0; j< counts[num]; j++){
                nums[i] = num;
                i++;
            }
        }
    }
}