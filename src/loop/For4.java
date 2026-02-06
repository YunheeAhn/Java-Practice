package loop;

// for문 4
public class For4 {
    public static void main(String[] args) {
        // 문제 : 1부터 누적해서 더하다가 합이 10보다 크면 종료하는 함수를 작성하시오
        int sum = 0;

        for(int i = 1; ; i++ ) {
            sum = sum + i;
            if (sum > 10) {
                System.out.println("합이 10보다 크면 종료: i= " + i + " sum= " + sum);
                break;
            }
        }
        // 실행 결과
        // 합이 10보다 크면 종료: i= 5 sum= 15

        // 카운터 변수가 명확 하거나, 반복 횟수가 정해진 경우
        // for문을 사용하는 것이 구조적으로 더 깔끔하고, 유지보수 하기 좋음


        // 참고
        // for문을 더 편리하게 사용할 수 있도록 도와주는 향상된 for문이 있음
        // for-each 문
    }
}
