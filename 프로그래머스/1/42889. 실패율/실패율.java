/*
신규 사용자와 기존 사용자 사이에 스테이지 차이가 너무 큰 것이 문제 -> 신규 사용자 급감
개발자는 동적으로 게임 시간을 늘려서 난이도를 조절하기로 했음
실패율을 구하는 부분에서 위기 발생

[실패율 수식]
- 스테이지에 도달했으나 아직 클리어하지 못한 플레이어의 수 / 스테이지에 도달한 플레이어 수

- 전체 스테이지의 개수 N
- 게임 사용자가 현재 멈춰있는 스테이지의 번호가 담긴 번호 배열 stages

목표 : 실패율이 높은 스테이지부터 내림차순으로 스테이지의 번호가 담겨있는 배열을 return
*/
import java.util.*;

class Solution {
    public int[] solution(int N, int[] stages) {
        int tryUser = stages.length;
        double[] fail = new double[N];
        Arrays.sort(stages);
        
        int index = 0;
        int count = 0;
        
        while (true) {
            count++;
            index++;
            
            if (index == stages.length) {
                if (stages[index - 1] > N) {
                    break;
                }
                
                fail[stages[index - 1] - 1] = (double)count / tryUser;
                break;
            }
            
            if (stages[index] != stages[index - 1]) {
                fail[stages[index - 1] - 1] = (double)count / tryUser;
                tryUser -= count;
                count = 0;
            }
        }
        
        Integer[] stageNumbers = new Integer[N];
        for (int i = 0; i < N; i++) {
            stageNumbers[i] = i + 1;
        }

        Arrays.sort(stageNumbers, (a, b) -> {
            int byFailureRate = Double.compare(fail[b - 1], fail[a - 1]);

            if (byFailureRate != 0) {
                return byFailureRate;
            }

            return Integer.compare(a, b);
        });

        int[] answer = new int[N];
        for (int i = 0; i < N; i++) {
            answer[i] = stageNumbers[i];
        }
        return answer;
    }
}