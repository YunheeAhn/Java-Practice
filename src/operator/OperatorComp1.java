package operator;

// 비교 연산자 1
public class OperatorComp1 {
    public static void main(String[] args) {
        int a = 2;
        int b = 3;

        System.out.println(a == b); // false
        System.out.println(a != b); // true
        System.out.println(a > b); // false
        System.out.println(a < b); // true
        System.out.println(a >= b); // false
        System.out.println(a <= b); // true

        // 결과를 boolean 변수에 담을 수 있음
        boolean result1 = a== b;
        System.out.println(result1); // false

        // 비교 연산자
        // == : 동등성 비교
        // != : 불일치 비교
        // > : 큰 값 비교
        // < : 작은 값 비교
        // >= : 크거나 같다
        // <= : 작거나 같다



        // 문자열 비교
        // .equals() 메서드 사용

    }
}
