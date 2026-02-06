package loop;

// 반복문 break1
public class Break1 {
    public static void main(String[] args) {
        // break : 반복문 즉시 종료
        // continue : 반복문의 나머지 부분 건너뛰고 다음 반복문 진행

        // 문제 : 1부터 시작해서 계속 누적해서 더하다가 합계가 10보다 처음으로 큰 값을 구하시오

        int sum = 0;
        int i = 1;

        while(true) {
            sum = sum + i;
            if (sum > 10) {
                System.out.println("합이 10보다 크면 종료 : i= " + i + " sum= " + sum);
                break;
            }

            i++;
        }

        // 실행 결과
        // 합이 10보다 크면 종료 : i= 5 sum= 15

        // sum 이 10보다 클때 break를 통해 while문을 종료한다.
        // 만약 break가 없다면 while(true) {} 이기 때문에
        // 조건식이 항상 true라 무한 반복 된다.
    }
}
