package loop;

// for문 3
public class For3 {
    public static void main(String[] args) {
        // for문에서 초기식, 조건식, 증감식은 선택
        // 모두 생략해도 됨. 단, 세미콜론은 유지

        // for(;;) { } => while(true) {} 와 같은 코드

        // 문제 : 1부터 누적해서 더하다가 합이 10보다 크면 종료하는 함수를 작성하시오
        int sum = 0;
        int i = 1;

        for(; ; ) {
            sum = sum + i;
            if (sum > 10) {
                System.out.println("합이 10보다 크면 종료: i= " + i + " sum= " + sum);
                break;
            }
        }
        // 실행 결과
        // 합이 10보다 크면 종료: i= 5 sum= 15


        // for 문은 조건식이 없으면 무한 반복함
        // for 문 안 sum > 10 조건을 만족하면 break를 사용하여 for문을 빠져나간다

        // For4 로 더 자세히 알아보자
    }
}
