package loop;

// 중첩 반복문1
public class Nested1 {
    public static void main(String[] args) {
        // 외부 for문
        for(int i = 0; i < 2; i ++) {
            System.out.println("외부 for문 시작 i : " + i);
            // 단독 for문일 때, 실행 결과
            // 외부 for문 시작 i : 0
            // 외부 for문 시작 i : 1

            // for문 내부에서 for문 한 번 더 사용
            for(int j = 0; j < 3; j++) {
                System.out.println("-> 내부 for문 시작 j : " + j);
            }
            System.out.println("외부 for문 종료 i : " + i);
        }

        // 중첩 for문 일 때 실행 결과
        // 외부 for문 시작 i : 0
        // -> 내부 for문 시작 j : 0
        // -> 내부 for문 시작 j : 1
        // -> 내부 for문 시작 j : 2
        // 외부 for문 종료 i : 0
        // 외부 for문 시작 i : 1
        // -> 내부 for문 시작 j : 0
        // -> 내부 for문 시작 j : 1
        // -> 내부 for문 시작 j : 2
        // 외부 for문 종료 i : 1

        // 중첩 for문은
        // 외부 for문의 조건식 x 내부 for문의 조건식 만큼 실행
    }
}
