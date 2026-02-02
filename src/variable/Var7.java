package variable;

// 변수의 타입 종류 1
public class Var7 {
    public static void main(String[] args) {
        // 정수타입
        int a = 10; // 10 : 정수 리터럴

        // 실수타입 (마이너스 포함)
        double b = 10.5; // 10.5 : 실수 리터럴

        // 불리언타입 (true, false)
        // 참 거짓 판단
        boolean c = true; // true : 불리언 리터럴

        // 문자(1)타입
        // 작은 따옴표
        char d = 'A'; // A : 문자 리터럴

        // 문자열타입
        // 큰 따옴표
        String e = "Hello Java"; // Hello Java : 문자열 리터럴

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);


        // 오류 발생되는 코드
        // int z = "백원";
        // 정수 타입인데, 문자열이 들어가 있음

        // 각 타입에 맞는 값을 넣어야 한다

        // 리터럴 : 코드에서 개발자가 직접 적은 고정된 값
        // 변수의 값은 변할 수 있지만 개발자가 직접 입력한 고정된 값
    }
}
