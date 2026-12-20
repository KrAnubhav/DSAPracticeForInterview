import java.util.*;
import java.io.*;

/*Input: nums = [2,7,11,15], target = 9

Output: [0,1]

*/

public class Main{
    
    public static int [] twoSum (int [] nums, int targetElement){
        
        HashMap<Integer, Integer> result = new HashMap<>();
        
        for(int i=0; i<nums.length; i++){
            
            int minus = targetElement - nums[i];
            
            if(result.containsKey(minus)){
                return new int [] {result.get(minus), i};
            }
            
            result.put(nums[i], i);
        }
        return new int []{};
    }
    
    public static void main(String [] args){
        int [] nums = {2,7,11,15};
        int target  = 9;
        int [] results = twoSum(nums, target);
        System.out.println(Arrays.toString(results));
    }
}