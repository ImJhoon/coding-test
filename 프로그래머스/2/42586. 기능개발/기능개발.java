import java.util.*;

public class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        
        Queue<Integer> queue = new ArrayDeque<>(); // 덱 -> 양방향 큐 -> 상황에 따라서 스택처럼도 쓸 수 있는 큐
        for (int i = 0; i < progresses.length; i++) {
            // for문을 사용해서 길이 같은 배열을 같은 인덱스로 일괄 조회
            int remain = 100 - progresses[i]; // 남은 일자
            int days = remain / speeds[i]; // 해당 작업이 몇 일 걸리는지 계산
            
            if (remain % speeds[i] != 0) {
                days++; // 나머지가 있을 경우 +1. // 삼항연산자를 해도 괜찮음
            }
            queue.add(days);
        }

        List<Integer> list = new ArrayList<>();
        while (!queue.isEmpty()) { // 안 비었다면...
            int first = queue.poll();
            System.out.println(first);
            int count = 1;

            while (!queue.isEmpty() // 배포될 게 남았고
                    // peek <- 제거하지 않고 첫 값(가장 오래된 값)을 보기
                    && queue.peek() <= first // 새로운 기능이 기존에 묶음에 있는 잔여 일보다 작으면
                    // peek 가장 오래된값 보기, poll 가장 오래된 값 보고 제거하기
            ) {
                queue.poll(); // 큐에서 제거하되 그 값을 쓰지 않고
                count++;
            }
            // 한 배포일에 묶인 기능 개수
            list.add(count);
        }

//        int[] answer = {};
        int[] answer = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            answer[i] = list.get(i);
        }
        return answer;
    }
}