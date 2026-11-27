import java.util.*;
public class unionarray {
    public static int[] unionarray(int[] nums1,int[] nums2) {
       
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums1){
            set.add(num);
        }
        for (int num : nums2){
            set.add(num);
        }
        int[] ans = new int[set.size()];
        int i = 0;

        for(int num : set ){
            ans[i] = num;
            i++; 
        }
        Arrays.sort(ans);
        return ans;


        
    }
    public static void main(String[] args) {
         int[] nums1 = {1, 2, 3, 4, 5};
        int[] nums2 = {1, 2, 7};
    int[] result = unionarray(nums1,nums2);
    System.out.println(Arrays.toString(result));

    
}
}                                                                                                                     
