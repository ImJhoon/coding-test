import java.util.*;

class Solution {
    public int solution(int[] nums) {
        int answer = 0;
        List<Integer> list = new ArrayList<>();
        
        for (int i = 0; i <= nums.length - 3; i++) {
            for (int j = i + 1; j <= nums.length - 2; j++) {
                for (int x = j + 1; x <= nums.length - 1; x++) {
                    list.add(nums[i] + nums[j] + nums[x]);
                } 
            }
        }
        
        System.out.println(list);
        
        for (int i : list) {
            boolean check = true;
            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    check = false;
                    break;
                }
            }
            
            if (check == true) {
                answer++;
            }
        }
        return answer;
    }
}