package operator;

// 논리 연산자
public class OperatorLogical1 {
    public static void main(String[] args) {
        System.out.println("&& AND 연산");
        System.out.println(true && true);
        System.out.println(true && false);

        System.out.println("&& OR 연산");
        System.out.println(true || true);
        System.out.println(true || false);

        System.out.println("! 연산");
        System.out.println(!true);
        System.out.println(!false);


        boolean a = true;
        boolean b = false;
        System.out.println(a && b);
        System.out.println(a || b);
        System.out.println(!a);
        System.out.println(!b);

        // 논리 연산자
        // && (그리고) : 둘 중 하나라도 거짓이면 거짓
        // || (또는) : 둘 중 하나라도 참이면 참
        // ! (부정) : 참->거짓, 거짓->참, 반대 결과

    }
}
