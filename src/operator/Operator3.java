package operator;

// 연산자 우선순위 1
public class Operator3 {
    public static void main(String[] args) {
        int sum1 = 1 + 2 * 3; // 1 + (2 * 3)
        int sum2 = (1 + 2) * 3; // (1 + 2 ) * 3

        System.out.println("sum1 = " + sum1);
        System.out.println("sum2 = " + sum2);

        // 수학 처럼 괄호 안 수식 계산 먼저
        // 수학 처럼 곱셈 먼저
    }
}
