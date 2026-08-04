package org.example;

import java.util.HashMap;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        int[] nums = {9,13,11,10};

        System.out.println(longestBalanced(nums));
    }

    public static int longestBalanced(int[] nums) {
        int result=Integer.MIN_VALUE;
        int start = 0;
        int n = nums.length;

        Map<Integer, Integer> map = new HashMap<Integer, Integer>();
        Set<Integer> evenSet = new HashSet<Integer>();
        Set<Integer> oddSet = new HashSet<Integer>();

        for(int i=0; i < n ; i++){
            for(int j=i; j<n; j++){
                  if(nums[j]%2==0)evenSet.add(nums[j]);
                else oddSet.add(nums[j]);
                map.put(nums[j], map.getOrDefault(nums[j], 0 ) + 1);
                if(evenSet.size() == oddSet.size()) {
                    result= Math.max(result, j-i+1);
                }
            }
            map.put(nums[i], map.get(nums[i]) - 1);
            if(map.get(nums[i])==0){
                if(nums[i]%2==0) evenSet.remove(nums[i]);
                else oddSet.remove(nums[i]);
            }
        }
        return Math.max(result, 0);
    }
}
