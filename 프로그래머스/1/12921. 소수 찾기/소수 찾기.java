import java.util.*;

class Solution {
    public int solution(int n) {
        int answer = 0;
        boolean[] composite = new boolean[n + 1];
        
        for (int p = 2; p * p <= n; p++) {
            if (composite[p]) {
                continue;
            }

            for (int multiple = p * p; multiple <= n; multiple += p) {
                composite[multiple] = true;
            }
        }
        
        for (int i = 2; i <= n; i++) {
            if (composite[i] == false) {
                answer++;
            }
        }
        
        return answer;
    }
}