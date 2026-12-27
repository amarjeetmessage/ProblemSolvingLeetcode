// class Solution {
//     public int[] rearrangeArray(int[] nums) {
//         int n = nums.length;

//         int[] arr1 = new int[n/2];
//         int[] arr2 = new int[n/2];

//         int arr1idx = 0;
//         int arr2idx = 0;
//         for(int i = 0; i<n; i++) {
//             if(nums[i] > 0){
//                 arr1[arr1idx] = nums[i];
//                 arr1idx++;
//             }else{
//                 arr2[arr2idx] = nums[i];
//                 arr2idx++;
//             }
//         }

//         int[] ans = new int[n];
//         ans[0] = arr1[0];
//         ans[1] = arr2[0];

//         int idx = 1;

       
//         for(int i = 2; i<n; i = i+2){
//             ans[i] = arr1[idx];
//             ans[i+1] = arr2[idx];
//             idx++;
//         }
        
//         return ans;
//     }
// }



class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;

        int p1 = 0; 
        int p2 = 1;

        int[] ans = new int[n];

        for(int i = 0; i<n; i++) {
            if(nums[i] > 0){
                ans[p1] = nums[i];
                p1 = p1 + 2;
            }else{
                ans[p2] = nums[i];
                p2 = p2 + 2;
            }
        }

        return ans;
    }
}