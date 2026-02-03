package operator;

// 산술 연산자
public class Operator1 {
    public static void main(String[] args) {
        // 변수 초기화
        int a = 5;
        int b = 2;

        // 1. 덧셈 연산자
        int sum = a + b;
        System.out.println("a + b = " + sum);

        // 2. 뺄셈 연산자
        int diff = a - b;
        System.out.println("a - b = " + diff);

        // 3. 곱셈 연산자
        int multi = a * b;
        System.out.println("a * b = " + multi);

        // 4. 나눗셈 연산자
        int div = a / b; // -> 2.5
        System.out.println("a / b = " + div);
        // int형은 소수점 표현이 안됨
        // 추후 배울 형 변환을 통해 소수점을 표현 할 수 있다.
        // 0으로 나누는 것은 허용되지 않는다 -> 에러 발생 -> 이후 연산은 수행이 되지 안음

        // 5. 나머지 연산자
        int mod = a % b; // 5/2 => 목 : 2, 나머지 : 1
        System.out.println("a % b = " + mod);
    }
}
