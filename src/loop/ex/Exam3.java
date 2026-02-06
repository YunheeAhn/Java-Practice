package loop.ex;

// 문제 3
// 반복문 사용하여 1부터 max까지의 합을 계산 하고 출력
// sum 이라는 변수 사용하여 누적함 표현
// i라는 변수 사용하여 카운트
// max 임의 지정
// while, for문 둘 다 사용

public class Exam3 {
    public static void main(String[] args) {
        // 1. while 문
        int max = 5;

        int sum = 0;
        int i = 1;
        while(i <= max) {
            sum += i;
            i++;
        }
        System.out.println("while문 : " + sum);

        // 실행 결과
        // while문 : 15

        // 2. for 문
        int maxs = 5;
        int sums = 0;

        for(int j = 1; j <= maxs; j++) {
            sums += j;
        }
        System.out.println("for문 : " + sums);
        // 실행 결과
        // while문 : 15
    }
}
