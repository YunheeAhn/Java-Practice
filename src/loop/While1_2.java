package loop;

// while 문 1_2
public class While1_2 {
    public static void main(String[] args) {
        int count = 0;

        while (count < 3) {
            count = count + 1;
            System.out.println("현재 숫자는" + count);
        }
        // 실행 결과
        // 현재 숫자는1
        // 현재 숫자는2
        // 현재 숫자는3

        // while(조건식) {실행 코드}
        // while문의 조건식이 거짓이 될 때까지 반복
    }
}
