package loop;

// 반복문 continue
public class Continue1 {
    public static void main(String[] args) {

        int i = 1;

        while(i <= 5) {
            if (i == 3) {
                i++;
                continue;
            }
            System.out.println(i);
            i++;
        }

        // 실행 결과
        // 1
        // 2
        // 4
        // 5

        // 정수 i의 값이 3일때는 i 값을 하나 증가 하고, continue 실행
        // i=3인 경우엔 출력하지 않고, i<=5조건식으로 이동
    }
}
