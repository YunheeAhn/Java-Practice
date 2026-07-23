package method;

// 메서드 오버로딩
// 매개변수 타입이 다른 경우 오버로딩

public class OverLoading2 {
    public static void main(String[] args) {
        myMethod(1,2.52);
        myMethod(1.2,2);
        myMethod(10,2.2222);

    }

    public static void myMethod(int a, double b) {
        System.out.println("정수 a, 실수 b");
        // 정수 a, 실수 b
    }

    public static void myMethod(double a, int b) {
        System.out.println("실수 a, 정수 b");
        // 실수 a, 정수 b
    }

}
// 실행 결과
// 정수 a, 실수 b
// 실수 a, 정수 b
// 정수 a, 실수 b
