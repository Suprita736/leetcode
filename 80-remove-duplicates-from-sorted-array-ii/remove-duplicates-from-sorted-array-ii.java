class Solution {
    public int removeDuplicates(int[] nums) {
        int i = 0, j = 1,k = -1,l = -1,c = 1;
        while(j < nums.length){
            if(nums[i] == nums[j]){
                c++;
                if(c > 2){
                    if(k == -1){
                        k = j;
                        l = j;
                    } 
                    else l = j;
                }
                else if(c <= 2 && k != -1){
                    int t = nums[j];
                    nums[j] = nums[k];
                    nums[k] = t;
                    k++;
                    l++;
                }
                j++;
            }
            else if(nums[i] != nums[j]){
                i = j;
                c = 1;
                if(k != -1){
                    int t = nums[i];
                    nums[i] = nums[k];
                    nums[k] = t;
                    i = k;
                    k++;
                    l++;
                }
                j++;
            }
        }
        if(k == -1) return nums.length;
        return k;
    }
}