class Solution {
    public void rotate(int[] nums, int k) {

        int n =nums.length;
int d= k % n;
int[]temp =new int[d];

for(int i =0 ; i<d ; i++){
    temp[i] =nums[n-d+i];
}

for(int i=n-1;i>=d;i--){
    nums[i]=nums[i-d];
}

        for(int i= 0;i<d;i++){
            nums[i]=temp[i];
        }
    }
}