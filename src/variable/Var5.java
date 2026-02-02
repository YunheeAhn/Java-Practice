package variable;

// 변수 초기화
public class Var5 {
    public static void main(String[] args) {
        // 1. 변수 선언과 초기화를 각각 따로 하는 방법

        int a;// 변수 선언
        a = 1;// 변수 초기화

        System.out.println(a);

        // 2. 변수 선언과 초기화를 한번에 하는 방법
        int b = 2;
        System.out.println(b);

        // 3. 여러개의 변수를 선언과 초기화를 한번에
        int c = 3, d = 4;
        System.out.println(c);
        System.out.println(d);

        // 변수는 꼭 초기화를 해야 함
        // 변수 초기화를 사용하지 않고 사용 했을 때는 Var6에서 알아보자
    }
}
