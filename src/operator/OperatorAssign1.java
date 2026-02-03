package operator;

// 대입 연산자
public class OperatorAssign1 {
    public static void main(String[] args) {
        // 축약 복합 대입 연산자
        // 산술 연산자, 대입 연산자를 한번에 축약해서 사용
        // 종류 : += -= *= /= %=

        int a = 5;
        a += 3; // (5 + 3) 계산 후 a 에 결과값 대입
        System.out.println("a += 3 결과 : " + a); // 8

        a -= 2;
        System.out.println("a -= 2 결과 : " + a); // 6

        a *= 4;
        System.out.println("a *= 4 결과 : " + a); // 24

        a /= 3;
        System.out.println("a /= 3 결과 : " + a); // 8

        a &= 5;
        System.out.println("a %= 5 결과 : " + a); // 3 : 나머지값 구하는 연산자

    }
}
